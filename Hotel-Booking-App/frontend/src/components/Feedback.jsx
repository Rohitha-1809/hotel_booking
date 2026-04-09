export function Loader() { return <div className="p-4 text-center">Loading...</div>; }
export function Alert({ text }) { return text ? <div className="bg-amber-100 text-amber-800 p-2 rounded mb-3">{text}</div> : null; }
