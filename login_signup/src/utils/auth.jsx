export const loginUser = (token, role) => {
  localStorage.setItem("token", token);
  localStorage.setItem("role", role);
};

export const logoutUser = () => {
  localStorage.clear();
};

export const isAuthenticated = () => {
  return !!localStorage.getItem("token");
};

export const getRole = () => {
  return localStorage.getItem("role");
};
