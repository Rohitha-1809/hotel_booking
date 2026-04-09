export default function BookingForm({ form, setForm, onSubmit }) {
  return (
    <div className="bg-white shadow rounded p-4 space-y-3">
      <input type="date" className="border rounded p-2 w-full" value={form.checkIn} onChange={(e) => setForm({ ...form, checkIn: e.target.value })} />
      <input type="date" className="border rounded p-2 w-full" value={form.checkOut} onChange={(e) => setForm({ ...form, checkOut: e.target.value })} />
      <button onClick={onSubmit} className="bg-indigo-600 text-white w-full p-2 rounded">Confirm Booking</button>
    </div>
  );
}
