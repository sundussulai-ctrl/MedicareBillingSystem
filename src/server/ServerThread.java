package server;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

public class ServerThread extends Thread {

    private Socket socket;

    public ServerThread(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            DataInputStream in = new DataInputStream(socket.getInputStream());
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());

            // Read data from client
            int patientId = in.readInt();
            String visitDate = in.readUTF();
            String patientType = in.readUTF();
            String serviceCode = in.readUTF();

            // Simple billing logic
            double serviceCharge = 100.0;

            if (serviceCode.equalsIgnoreCase("LAB")) {
                serviceCharge = 50.0;
            } else if (serviceCode.equalsIgnoreCase("MRI")) {
                serviceCharge = 180.0;
            }

            double discount = 0.10 * serviceCharge; // 10% insurance discount
            double finalBill = serviceCharge - discount;

            if (patientType.equalsIgnoreCase("Emergency")) {
                finalBill += 20;
            }

            String message =
                    "Patient ID: " + patientId +
                            "\nService Code: " + serviceCode +
                            "\nService Charge: " + serviceCharge +
                            "\nDiscount: " + discount;

            // Send result back to client
            out.writeDouble(finalBill);
            out.writeUTF(message);

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
