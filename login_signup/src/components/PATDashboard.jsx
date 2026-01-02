import { useEffect, useState } from "react";
import { authFetch } from "../api/authApi";
import { logoutUser } from "../utils/auth";
import { useNavigate } from "react-router-dom";

export default function PatDashboard() {
  const [tasks, setTasks] = useState([]);
  const [menuOpen, setMenuOpen] = useState(false);
  const navigate = useNavigate();

  const loadTasks = async () => {
    const res = await authFetch("http://localhost:8088/api/tasks/pat");
    setTasks(await res.json());
  };

  const markDone = async (id) => {
    await authFetch(`http://localhost:8088/api/tasks/${id}/done`, {
      method: "PUT",
    });
    loadTasks();
  };

  const logout = () => {
    logoutUser();
    navigate("/login");
  };

  useEffect(() => {
    loadTasks();
  }, []);

  return (
    <div className="min-h-screen bg-slate-100">
      <header className="bg-white px-10 py-4 shadow flex justify-between items-center">
        <h1 className="text-xl font-semibold text-slate-800">
          PAT Dashboard
        </h1>

        <div className="relative">
          <button
            onClick={() => setMenuOpen(!menuOpen)}
            className="w-9 h-9 rounded-full hover:bg-slate-200 flex items-center justify-center text-xl"
          >
            ⋮
          </button>

          {menuOpen && (
            <div className="absolute right-0 mt-2 w-32 bg-white rounded-lg shadow border">
              <button
                onClick={logout}
                className="w-full px-4 py-2 text-left text-red-600 hover:bg-slate-100 rounded-lg"
              >
                Logout
              </button>
            </div>
          )}
        </div>
      </header>

      <main className="max-w-3xl mx-auto p-8 space-y-4">
        {tasks.map((t) => (
          <div
            key={t.id}
            className="bg-white rounded-xl shadow-sm p-4 flex justify-between items-center hover:shadow-md transition"
          >
            <p className="font-medium text-slate-800">{t.title}</p>

            {t.status === "PENDING" ? (
              <button
                onClick={() => markDone(t.id)}
                className="bg-green-600 text-white px-4 py-1 rounded-lg hover:bg-green-700 transition"
              >
                Done
              </button>
            ) : (
              <span className="text-green-600 font-medium">
                Completed
              </span>
            )}
          </div>
        ))}
      </main>
    </div>
  );
}
