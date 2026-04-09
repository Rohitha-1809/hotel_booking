import { useEffect, useState } from "react";
import { fetchHotels } from "../services/hotelService";
import SearchFilters from "../components/SearchFilters";
import HotelCard from "../components/HotelCard";

export default function HotelListing() {
  const [location, setLocation] = useState("");
  const [checkIn, setCheckIn] = useState("");
  const [checkOut, setCheckOut] = useState("");
  const [hotels, setHotels] = useState([]);

  const load = async () => {
    const { data } = await fetchHotels(location, checkIn, checkOut);
    setHotels(data);
  };

  useEffect(() => { load(); }, []);

  return (
    <div className="max-w-6xl mx-auto p-6 space-y-4">
      <SearchFilters
        location={location}
        setLocation={setLocation}
        checkIn={checkIn}
        setCheckIn={setCheckIn}
        checkOut={checkOut}
        setCheckOut={setCheckOut}
        onSearch={load}
      />
      <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-4">{hotels.map((h) => <HotelCard key={h.id} hotel={h} />)}</div>
    </div>
  );
}
