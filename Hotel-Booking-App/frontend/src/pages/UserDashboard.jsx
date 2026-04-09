import { useEffect, useState } from "react";
import { cancelBooking, getUserBookings } from "../services/bookingService";

export default function UserDashboard() {
  const [bookings, setBookings] = useState([]);
  const load = async () => setBookings((await getUserBookings()).data);
  useEffect(() => { load(); }, []);

  const cancel = async (id) => { await cancelBooking(id); load(); };

  return (
    <div className="max-w-4xl mx-auto p-6">
      <h2 className="text-xl font-bold mb-3">My Bookings</h2>
      <div className="space-y-3">
        {bookings.map((b) => (
          <div key={b.id} className="bg-white p-4 rounded shadow flex justify-between">
            <div>
              <p>ID: {b.bookingId}</p>
              <p>{b.checkIn} to {b.checkOut}</p>
              <p>Total: ${b.totalPrice}</p>
              <p className={`text-sm font-medium ${b.status === "CANCELLED" ? "text-red-600" : "text-emerald-600"}`}>
                Status: {b.status || "CONFIRMED"}
              </p>
            </div>
            {b.status !== "CANCELLED" && (
              <button className="text-red-600" onClick={() => cancel(b.id)}>Cancel</button>
            )}
          </div>
        ))}
      </div>
    </div>
  );
}
