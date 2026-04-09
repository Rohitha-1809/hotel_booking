import { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";
import { fetchHotelById, fetchRoomsByHotel } from "../services/hotelService";

export default function HotelDetails() {
  const { id } = useParams();
  const navigate = useNavigate();
  const [hotel, setHotel] = useState(null);
  const [rooms, setRooms] = useState([]);
  const [checkIn, setCheckIn] = useState("");
  const [checkOut, setCheckOut] = useState("");

  const loadRooms = async (inDate = checkIn, outDate = checkOut) => {
    const r = await fetchRoomsByHotel(id, inDate || undefined, outDate || undefined);
    setRooms(r.data);
  };

  useEffect(() => {
    (async () => {
      const h = await fetchHotelById(id);
      setHotel(h.data);
      await loadRooms("", "");
    })();
  }, [id]);

  if (!hotel) return <div className="p-6">Loading...</div>;

  return (
    <div className="max-w-5xl mx-auto p-6">
      <h2 className="text-2xl font-bold">{hotel.name}</h2>
      <p>{hotel.location}</p>
      <p className="my-2">{hotel.description}</p>
      <div className="bg-white p-3 rounded shadow mb-3 flex gap-2">
        <input type="date" className="border rounded p-2" value={checkIn} onChange={(e) => setCheckIn(e.target.value)} />
        <input type="date" className="border rounded p-2" value={checkOut} onChange={(e) => setCheckOut(e.target.value)} />
        <button className="bg-indigo-600 text-white px-3 rounded" onClick={() => loadRooms(checkIn, checkOut)}>Check Availability</button>
      </div>
      <h3 className="font-semibold mt-5 mb-2">Rooms</h3>
      <div className="grid md:grid-cols-2 gap-3">
        {rooms.map((room) => (
          <div key={room.id} className="bg-white rounded shadow p-3">
            {(() => {
              const totalUnits = room.totalUnits ?? 1;
              const availableUnits = room.availableUnits ?? totalUnits;
              return (
                <>
                  <p>{room.type}</p>
                  <p>Accommodation: {room.capacity}</p>
                  <p>Available: {availableUnits}/{totalUnits}</p>
                  <p>${room.price} / night</p>
                </>
              );
            })()}
            <button
              disabled={(room.availableUnits ?? room.totalUnits ?? 1) < 1}
              className="mt-2 bg-indigo-600 disabled:bg-slate-300 text-white px-3 py-1 rounded"
              onClick={() => navigate(`/book/${room.id}`)}
            >
              {(room.availableUnits ?? room.totalUnits ?? 1) < 1 ? "Sold Out" : "Book"}
            </button>
          </div>
        ))}
      </div>
    </div>
  );
}
