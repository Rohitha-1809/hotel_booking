import api from "./api";
export const fetchHotels = (location, checkIn, checkOut) =>
  api.get("/hotels", { params: { location, checkIn, checkOut } });
export const fetchHotelById = (id) => api.get(`/hotels/${id}`);
export const fetchRoomsByHotel = (hotelId, checkIn, checkOut) =>
  api.get(`/rooms/hotel/${hotelId}`, { params: { checkIn, checkOut } });
export const createHotel = (payload) => api.post("/hotels", payload);
export const updateHotel = (id, payload) => api.put(`/hotels/${id}`, payload);
export const deleteHotel = (id) => api.delete(`/hotels/${id}`);
export const createRoom = (payload) => api.post("/rooms", payload);
