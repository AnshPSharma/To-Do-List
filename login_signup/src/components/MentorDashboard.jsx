import { useEffect, useState } from "react";
import { authFetch } from "../api/authApi";
import { logoutUser } from "../utils/auth";
import { useNavigate } from "react-router-dom";

export default function MentorDashboard() {
  const [tasks, setTasks] = useState([]);
  const [title, setTitle] = useState("");
  const [patEmail, setPatEmail] = useState("");
  const [menuOpen, setMenuOpen] = useState(false);
  const navigate = useNavigate();

  const loadTasks = async () => {
    const res = await authFetch("http://localhost:8088/api/tasks/mentor");
    setTasks(await res.json());
  };

  const addTask = async () => {
    const res = await authFetch(
      `http://localhost:8088/api/tasks/mentor?title=${title}&patEmail=${patEmail}`,
      { method: "POST" }
    );

    if (!res.ok) {
      alert(await res.text());
      return;
    }

    setTitle("");
    setPatEmail("");
    loadTasks();
  };

  const deleteTaskList = async (email) => {
  const res = await authFetch(
    `http://localhost:8088/api/tasks/mentor?patEmail=${email}`,
    { method: "DELETE" }
  );

  if (!res.ok) {
    alert(await res.text());
    return;
  }

  loadTasks();
};

  const logout = () => {
    logoutUser();
    navigate("/login");
  };

  const groupedTasks = tasks.reduce((acc, t) => {
    acc[t.patEmail] = acc[t.patEmail] || [];
    acc[t.patEmail].push(t);
    return acc;
  }, {});

  useEffect(() => {
    loadTasks();
  }, []);

  return (
    <div className="min-h-screen bg-slate-100">
      <header className="bg-white shadow px-10 py-4 flex justify-between">
        <h1 className="font-semibold text-lg">Mentor Dashboard</h1>

        <div className="relative">
          <button onClick={() => setMenuOpen(!menuOpen)}>⋮</button>
          {menuOpen && (
            <div className="absolute right-0 bg-white shadow rounded">
              <button
                onClick={logout}
                className="px-4 py-2 text-red-600"
              >
                Logout
              </button>
            </div>
          )}
        </div>
      </header>

      <main className="max-w-4xl mx-auto p-8 space-y-8">
        <div className="bg-white p-6 rounded shadow">
          <div className="flex gap-4">
            <input
              value={title}
              onChange={(e) => setTitle(e.target.value)}
              placeholder="Task"
              className="border p-2 flex-1"
            />
            <input
              value={patEmail}
              onChange={(e) => setPatEmail(e.target.value)}
              placeholder="PAT email"
              className="border p-2 flex-1"
            />
            <button onClick={addTask} className="bg-blue-600 text-white px-4">
              Add
            </button>
          </div>
        </div>

        {Object.entries(groupedTasks).map(([email, list]) => {
          const allDone = list.every(t => t.status === "DONE");

          return (
            <div key={email} className="bg-white p-5 rounded shadow space-y-3">
              <div className="flex justify-between">
                <h3 className="font-semibold">{email}</h3>
                {allDone && (
                  <button
                    onClick={() => deleteTaskList(email)}
                    className="text-red-600 text-sm"
                  >
                    Delete List
                  </button>
                )}
              </div>

              {list.map(t => (
                <div key={t.id} className="flex justify-between border p-2 rounded">
                  <span>{t.title}</span>
                  <span className="text-sm">{t.status}</span>
                </div>
              ))}
            </div>
          );
        })}
      </main>
    </div>
  );
}
