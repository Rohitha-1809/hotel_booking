import { Link, useNavigate } from "react-router-dom";

export default function Navbar() {
  const navigate = useNavigate();
  const token = localStorage.getItem("token");
  const role = localStorage.getItem("role");

  const logout = () => {
    localStorage.clear();
    navigate("/auth");
  };

  return (
    <nav className="bg-white shadow p-4 flex justify-between">
      <Link to="/" className="font-bold text-indigo-600">Hotel Booking</Link>
      <div className="space-x-4">
        <Link to="/hotels">Hotels</Link>
        {token && <Link to="/dashboard">Dashboard</Link>}
        {token && role === "ROLE_ADMIN" && <Link to="/admin">Admin</Link>}
        {!token ? <Link to="/auth">Login</Link> : <button onClick={logout}>Logout</button>}
      </div>
    </nav>
  );
}
