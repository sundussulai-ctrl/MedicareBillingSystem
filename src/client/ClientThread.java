package client;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class ClientThread extends Thread {

    @Override
    public void run() {
        try {
            // Connect to server
            Socket socket = new Socket("localhost", 6000);

            DataInputStream in = new DataInputStream(socket.getInputStream());
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());

            Scanner scanner = new Scanner(System.in);

            // User input
            System.out.print("Enter Patient ID: ");
            int patientId = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter Visit Date (YYYY-MM-DD): ");
            String visitDate = scanner.nextLine();

            System.out.print("Enter Patient Type (Outpatient/Inpatient/Emergency): ");
            String patientType = scanner.nextLine();

            System.out.print("Enter Service Code: ");
            String serviceCode = scanner.nextLine();

            // Send data to server
            out.writeInt(patientId);
            out.writeUTF(visitDate);
            out.writeUTF(patientType);
            out.writeUTF(serviceCode);

            // Receive result
            double finalBill = in.readDouble();
            String message = in.readUTF();

            System.out.println("\n--- Billing Result ---");
            System.out.println(message);
            System.out.println("Final Bill Amount: " + finalBill + " OMR");

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
