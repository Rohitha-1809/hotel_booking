import { useState } from "react";
import { login, register } from "../services/authService";
import { useNavigate } from "react-router-dom";

export default function AuthPage() {
  const [isLogin, setIsLogin] = useState(true);
  const [form, setForm] = useState({ name: "", email: "", password: "" });
  const navigate = useNavigate();

  const submit = async () => {
    const { data } = isLogin ? await login({ email: form.email, password: form.password }) : await register(form);
    localStorage.setItem("token", data.token);
    localStorage.setItem("role", data.role);
    navigate("/");
  };

  return (
    <div className="max-w-md mx-auto p-6 bg-white shadow rounded mt-10 space-y-3">
      {!isLogin && <input className="border p-2 rounded w-full" placeholder="Name" onChange={(e) => setForm({ ...form, name: e.target.value })} />}
      <input className="border p-2 rounded w-full" placeholder="Email" onChange={(e) => setForm({ ...form, email: e.target.value })} />
      <input className="border p-2 rounded w-full" placeholder="Password" type="password" onChange={(e) => setForm({ ...form, password: e.target.value })} />
      <button className="bg-indigo-600 text-white p-2 rounded w-full" onClick={submit}>{isLogin ? "Login" : "Register"}</button>
      <button className="text-sm text-indigo-600" onClick={() => setIsLogin(!isLogin)}>{isLogin ? "Create account" : "Already have an account?"}</button>
    </div>
  );
}
