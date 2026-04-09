import { useState } from "react";
import { useParams, useNavigate } from "react-router-dom";
import BookingForm from "../components/BookingForm";
import { createBooking } from "../services/bookingService";

export default function BookingPage() {
  const { roomId } = useParams();
  const navigate = useNavigate();
  const [form, setForm] = useState({ checkIn: "", checkOut: "" });

  const submit = async () => {
    try {
      const { data } = await createBooking({ roomId, checkIn: form.checkIn, checkOut: form.checkOut });
      window.alert(`Booking ${data.status || "CONFIRMED"}.\nBooking ID: ${data.bookingId}`);
      navigate("/dashboard");
    } catch (error) {
      window.alert(`Booking not confirmed.\n${error?.response?.data?.message || "Please try again."}`);
    }
  };

  return <div className="max-w-md mx-auto p-6"><BookingForm form={form} setForm={setForm} onSubmit={submit} /></div>;
}
