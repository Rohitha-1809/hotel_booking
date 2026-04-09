export default function SearchFilters({
  location,
  setLocation,
  checkIn,
  setCheckIn,
  checkOut,
  setCheckOut,
  onSearch,
}) {
  return (
    <div className="bg-white p-4 rounded shadow flex gap-2">
      <input className="border rounded p-2 flex-1" placeholder="Search by location" value={location} onChange={(e) => setLocation(e.target.value)} />
      <input className="border rounded p-2" type="date" value={checkIn} onChange={(e) => setCheckIn(e.target.value)} />
      <input className="border rounded p-2" type="date" value={checkOut} onChange={(e) => setCheckOut(e.target.value)} />
      <button className="bg-indigo-600 text-white px-4 rounded" onClick={onSearch}>Search</button>
    </div>
  );
}
