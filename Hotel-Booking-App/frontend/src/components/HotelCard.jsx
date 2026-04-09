import { Link } from "react-router-dom";

export default function HotelCard({ hotel }) {
  return (
    <div className="bg-white shadow rounded p-4 hover:shadow-lg transition">
      <h3 className="font-semibold text-lg">{hotel.name}</h3>
      <p className="text-sm text-slate-500">{hotel.location}</p>
      <p className="my-2">{hotel.description}</p>
      <div className="flex flex-wrap gap-2 mb-2">{(hotel.amenities || []).map((a) => <span key={a} className="bg-indigo-100 text-indigo-700 text-xs px-2 py-1 rounded">{a}</span>)}</div>
      <Link to={`/hotels/${hotel.id}`} className="text-indigo-600">View details</Link>
    </div>
  );
}
