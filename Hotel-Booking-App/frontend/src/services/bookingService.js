import api from "./api";
export const createBooking = (payload) => api.post("/bookings", payload);
export const getUserBookings = () => api.get("/bookings/user");
export const cancelBooking = (id) => api.delete(`/bookings/${id}`);
export const getAllBookings = () => api.get("/bookings/all");
