import { useNavigate } from "react-router-dom";

export default function Home() {
  const navigate = useNavigate();
  return (
    <div className="max-w-5xl mx-auto p-6">
      <div className="bg-gradient-to-r from-indigo-600 to-violet-600 text-white rounded-xl p-10">
        <h1 className="text-4xl font-bold mb-3">Find Your Perfect Stay</h1>
        <p className="mb-5">Search hotels, compare rooms, and book in minutes.</p>
        <button onClick={() => navigate('/hotels')} className="bg-white text-indigo-700 px-4 py-2 rounded">Explore Hotels</button>
      </div>
    </div>
  );
}
