import { useState } from "react";

export default function App() {
  const [payments, setPayments] = useState([]);
  const [loading, setLoading] = useState(false);

  const fetchPayment = async () => {
    setLoading(true);

    await fetch("http://localhost:8081/payments/fetch", {
      method: "POST",
    });

    setLoading(false);
  };

  const loadPayments = async () => {
    const res = await fetch("http://localhost:8081/payments/latest");
    const data = await res.json();
    setPayments(data);
  };

  return (
      <div className="min-h-screen bg-gray-100 p-6">
        <div className="max-w-4xl mx-auto bg-white rounded-2xl shadow-lg p-6">

          <h1 className="text-3xl font-bold mb-6 text-gray-800">
            💳 Payment Dashboard
          </h1>

          {/* кнопки */}
          <div className="flex gap-4 mb-6">
            <button
                onClick={fetchPayment}
                className="bg-blue-600 hover:bg-blue-700 text-white px-4 py-2 rounded-xl"
            >
              {loading ? "Loading..." : "Fetch Payment"}
            </button>

            <button
                onClick={loadPayments}
                className="bg-gray-800 hover:bg-black text-white px-4 py-2 rounded-xl"
            >
              Load Latest
            </button>
          </div>

          {/* таблица */}
          <div className="border rounded-xl overflow-hidden">
            <table className="w-full text-left">
              <thead className="bg-gray-50 text-gray-600">
              <tr>
                <th className="p-3">Order ID</th>
                <th className="p-3">Amount</th>
                <th className="p-3">Currency</th>
                <th className="p-3">Created</th>
              </tr>
              </thead>

              <tbody>
              {payments.map((p) => (
                  <tr key={p.id} className="border-t hover:bg-gray-50">
                    <td className="p-3">{p.clientOrderId}</td>
                    <td className="p-3 font-semibold">{p.amount}</td>
                    <td className="p-3">{p.currency}</td>
                    <td className="p-3">
                      {new Date(p.createdAt).toLocaleString()}
                    </td>
                  </tr>
              ))}
              </tbody>
            </table>

            {payments.length === 0 && (
                <div className="p-4 text-center text-gray-400">
                  No payments yet
                </div>
            )}
          </div>
        </div>
      </div>
  );
}