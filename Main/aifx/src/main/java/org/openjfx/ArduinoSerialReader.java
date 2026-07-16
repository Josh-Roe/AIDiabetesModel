// package org.openjfx;

// import com.fazecast.jSerialComm.SerialPort;

// public class ArduinoSerialReader {
//     public static boolean Read = false;

//     public static String Reader() {
//         System.out.println("Listing all available serial ports:");
//         SerialPort[] serialPorts = SerialPort.getCommPorts();
//         for (SerialPort port : serialPorts) {
//             System.out.println(port.getSystemPortName() + " - " + port.getDescriptivePortName());
//         }

//         if (serialPorts.length == 0) {
//             System.out.println("No serial ports available. Check your Arduino connection and drivers.");
//             return null;
//         }

//         // Open a specific port
//         SerialPort comPort = serialPorts[2];  // Select the appropriate port if needed
//         System.out.println("Configuring port: " + comPort.getSystemPortName());

//         if (!comPort.openPort()) {
//             System.out.println("Failed to open port. Check if it is already in use or not available.");
//             return null;
//         }

//         comPort.setComPortParameters(9600, 8, SerialPort.ONE_STOP_BIT, SerialPort.NO_PARITY);
//         comPort.setComPortTimeouts(SerialPort.TIMEOUT_READ_SEMI_BLOCKING, 0, 100);

//         Read = true;

//         // Read data in a loop
//         try {
//             StringBuilder sb = new StringBuilder(); // StringBuilder to accumulate lines of data
//             while (Read) {
//                 byte[] readBuffer = new byte[1024];
//                 int numRead = comPort.readBytes(readBuffer, readBuffer.length);
//                 if (numRead > 0) {
//                     String receivedData = new String(readBuffer, 0, numRead);
//                     sb.append(receivedData); // Append received data to StringBuilder
//                     if (receivedData.contains("\n")) { // Check if a line terminator is received
//                         break; // Exit the loop after receiving a complete line
//                     }
//                 } else {
//                     System.out.println("No data received, waiting...");
//                     try {
//                         Thread.sleep(1000);  // Wait for 1 second before trying again
//                     } catch (InterruptedException e) {
//                         System.err.println("Thread interrupted: " + e.getMessage());
//                         break;
//                     }
//                 }
//             }
//             return sb.toString().trim(); // Return accumulated data as a single line
//         } finally {
//             if (comPort.isOpen()) {
//                 comPort.closePort();
//                 System.out.println("Port closed.");
//             }
//         }
//     }
// }


package org.openjfx;

import com.fazecast.jSerialComm.SerialPort;

public class ArduinoSerialReader {
    public static boolean Read = false;

    public static String Reader() {
        System.out.println("Listing all available serial ports:");
        SerialPort[] serialPorts = SerialPort.getCommPorts();
        for (SerialPort port : serialPorts) {
            System.out.println(port.getSystemPortName() + " - " + port.getDescriptivePortName());
        }

        if (serialPorts.length == 0) {
            System.out.println("No serial ports available. Check your Arduino connection and drivers.");
            return null;
        }

        // Open a specific port
        SerialPort comPort = serialPorts[2];  // Select the appropriate port if needed
        System.out.println("Configuring port: " + comPort.getSystemPortName());

        if (!comPort.openPort()) {
            System.out.println("Failed to open port. Check if it is already in use or not available.");
            return null;
        }

        System.out.println("Port opened successfully.");

        comPort.setComPortParameters(9600, 8, SerialPort.ONE_STOP_BIT, SerialPort.NO_PARITY);
        System.out.println("Port parameters set.");

        comPort.setComPortTimeouts(SerialPort.TIMEOUT_READ_SEMI_BLOCKING, 0, 100);
        System.out.println("Port timeouts set.");

        Read = true;

        // Clear the buffer before reading
        comPort.clearRTS();
        comPort.clearDTR();
        System.out.println("Port buffers cleared.");

        // Read data in a loop
        StringBuilder sb = new StringBuilder();
        String validLine = null;

        try {
            while (Read) {
                byte[] readBuffer = new byte[1024];
                int numRead = comPort.readBytes(readBuffer, readBuffer.length);
                System.out.println("Bytes read: " + numRead);

                if (numRead > 0) {
                    String receivedData = new String(readBuffer, 0, numRead);
                    System.out.println("Received data: " + receivedData);
                    sb.append(receivedData);

                    int newLineIndex;
                    while ((newLineIndex = sb.indexOf("\n")) != -1) {
                        String line = sb.substring(0, newLineIndex).trim();
                        sb.delete(0, newLineIndex + 1);

                        System.out.println("Extracted line: " + line);

                        if (!line.isEmpty() && line.contains("/")) {
                            validLine = line;
                            Read = false;
                            break;
                        }
                    }
                } else {
                    System.out.println("No data received, waiting...");
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        System.err.println("Thread interrupted: " + e.getMessage());
                        break;
                    }
                }

                if (validLine != null) {
                    break;
                }
            }
        } finally {
            if (comPort.isOpen()) {
                comPort.closePort();
                System.out.println("Port closed.");
            }
        }
        return validLine;
    }
}
