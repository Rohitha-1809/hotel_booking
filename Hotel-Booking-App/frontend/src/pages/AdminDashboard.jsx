import { useEffect, useState } from "react";
import { getAllBookings } from "../services/bookingService";
import { createHotel, createRoom, deleteHotel, fetchHotels, fetchRoomsByHotel, updateHotel } from "../services/hotelService";

export default function AdminDashboard() {
  const [bookings, setBookings] = useState([]);
  const [hotels, setHotels] = useState([]);
  const [showForm, setShowForm] = useState(false);
  const [editingHotelId, setEditingHotelId] = useState(null);
  const [selectedHotelId, setSelectedHotelId] = useState("");
  const [hotelRooms, setHotelRooms] = useState([]);
  const [form, setForm] = useState({
    name: "",
    location: "",
    description: "",
    amenities: "",
  });
  const [roomForm, setRoomForm] = useState({
    hotelId: "",
    type: "",
    price: "",
    capacity: "",
    totalUnits: "",
  });
  const [roomMessage, setRoomMessage] = useState("");

  const loadBookings = async () => setBookings((await getAllBookings()).data);
  const loadHotels = async () => setHotels((await fetchHotels()).data);

  useEffect(() => {
    (async () => {
      await loadBookings();
      await loadHotels();
    })();
  }, []);

  const resetForm = () => {
    setForm({ name: "", location: "", description: "", amenities: "" });
    setEditingHotelId(null);
    setShowForm(false);
  };

  const submitHotel = async () => {
    const payload = {
      ...form,
      amenities: form.amenities
        .split(",")
        .map((item) => item.trim())
        .filter(Boolean),
    };

    if (editingHotelId) {
      await updateHotel(editingHotelId, payload);
    } else {
      await createHotel(payload);
    }

    await loadHotels();
    resetForm();
  };

  const onEdit = (hotel) => {
    setEditingHotelId(hotel.id);
    setForm({
      name: hotel.name || "",
      location: hotel.location || "",
      description: hotel.description || "",
      amenities: (hotel.amenities || []).join(", "),
    });
    setShowForm(true);
  };

  const onDelete = async (id) => {
    await deleteHotel(id);
    await loadHotels();
  };

  const openRoomForm = async (hotelId) => {
    try {
      setRoomMessage("");
      setSelectedHotelId(hotelId);
      setRoomForm({ hotelId, type: "", price: "", capacity: "", totalUnits: "" });
      setHotelRooms((await fetchRoomsByHotel(hotelId)).data);
    } catch (error) {
      setRoomMessage(error?.response?.data?.message || "Unable to load rooms. Please retry.");
    }
  };

  const submitRoom = async () => {
    try {
      setRoomMessage("");
      await createRoom({
        hotelId: roomForm.hotelId,
        type: roomForm.type,
        price: Number(roomForm.price),
        capacity: Number(roomForm.capacity),
        totalUnits: Number(roomForm.totalUnits),
      });
      if (selectedHotelId) {
        setHotelRooms((await fetchRoomsByHotel(selectedHotelId)).data);
      }
      setRoomForm((prev) => ({ ...prev, type: "", price: "", capacity: "", totalUnits: "" }));
      setRoomMessage("Room added successfully.");
    } catch (error) {
      setRoomMessage(error?.response?.data?.message || "Unable to add room. Check input values.");
    }
  };

  return (
    <div className="max-w-5xl mx-auto p-6">
      <div className="flex items-center justify-between mb-3">
        <h2 className="text-xl font-bold">Hotel Management</h2>
        <button
          className="bg-indigo-600 text-white px-3 py-2 rounded"
          onClick={() => {
            if (showForm) resetForm();
            else setShowForm(true);
          }}
        >
          {showForm ? "Close Form" : "Add Hotel"}
        </button>
      </div>

      {showForm && (
        <div className="bg-white p-4 rounded shadow mb-5 space-y-2">
          <input
            className="border p-2 rounded w-full"
            placeholder="Hotel name"
            value={form.name}
            onChange={(e) => setForm({ ...form, name: e.target.value })}
          />
          <input
            className="border p-2 rounded w-full"
            placeholder="Location"
            value={form.location}
            onChange={(e) => setForm({ ...form, location: e.target.value })}
          />
          <textarea
            className="border p-2 rounded w-full"
            placeholder="Description"
            value={form.description}
            onChange={(e) => setForm({ ...form, description: e.target.value })}
          />
          <input
            className="border p-2 rounded w-full"
            placeholder="Amenities (comma separated)"
            value={form.amenities}
            onChange={(e) => setForm({ ...form, amenities: e.target.value })}
          />
          <div className="flex gap-2">
            <button className="bg-emerald-600 text-white px-3 py-2 rounded" onClick={submitHotel}>
              {editingHotelId ? "Update Hotel" : "Create Hotel"}
            </button>
            <button className="bg-slate-500 text-white px-3 py-2 rounded" onClick={resetForm}>
              Cancel
            </button>
          </div>
        </div>
      )}

      <div className="space-y-3 mb-8">
        {hotels.map((h) => (
          <div key={h.id} className="bg-white p-4 rounded shadow flex justify-between gap-4">
            <div>
              <p className="font-semibold">{h.name}</p>
              <p>{h.location}</p>
              <p className="text-sm text-slate-600">{h.description}</p>
            </div>
            <div className="flex gap-2">
              <button className="text-emerald-600" onClick={() => openRoomForm(h.id)}>Add Room</button>
              <button className="text-indigo-600" onClick={() => onEdit(h)}>Edit</button>
              <button className="text-red-600" onClick={() => onDelete(h.id)}>Delete</button>
            </div>
          </div>
        ))}
      </div>

      {selectedHotelId && (
        <div className="bg-white p-4 rounded shadow mb-8 space-y-3">
          <h3 className="font-semibold">Room Management</h3>
          {roomMessage && <p className="text-sm text-indigo-700">{roomMessage}</p>}
          <div className="grid md:grid-cols-5 gap-2">
            <input
              className="border p-2 rounded"
              placeholder="Room type"
              value={roomForm.type}
              onChange={(e) => setRoomForm({ ...roomForm, type: e.target.value })}
            />
            <input
              className="border p-2 rounded"
              type="number"
              min="0"
              placeholder="Price"
              value={roomForm.price}
              onChange={(e) => setRoomForm({ ...roomForm, price: e.target.value })}
            />
            <input
              className="border p-2 rounded"
              type="number"
              min="1"
              placeholder="Accommodation"
              value={roomForm.capacity}
              onChange={(e) => setRoomForm({ ...roomForm, capacity: e.target.value })}
            />
            <input
              className="border p-2 rounded"
              type="number"
              min="1"
              placeholder="No. of rooms"
              value={roomForm.totalUnits}
              onChange={(e) => setRoomForm({ ...roomForm, totalUnits: e.target.value })}
            />
            <button className="bg-emerald-600 text-white rounded px-3 py-2" onClick={submitRoom}>Create Room</button>
          </div>

          <div className="space-y-2">
            {hotelRooms.map((room) => (
              <div key={room.id} className="border rounded p-2 flex justify-between">
                <span>
                  {room.type} | Capacity: {room.capacity} | Available: {room.availableUnits ?? room.totalUnits ?? 1}/{room.totalUnits ?? 1}
                </span>
                <span>${room.price}</span>
              </div>
            ))}
          </div>
        </div>
      )}

      <h2 className="text-xl font-bold mb-3">All Bookings</h2>
      <div className="space-y-3">
        {bookings.map((b) => (
          <div key={b.id} className="bg-white p-4 rounded shadow">
            <p>Booking: {b.bookingId}</p>
            <p>User: {b.userId}</p>
            <p>Room: {b.roomId}</p>
            <p>Total: ${b.totalPrice}</p>
          </div>
        ))}
      </div>
    </div>
  );
}
