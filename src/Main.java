import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    private static List<Message> messages = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public static void main(String[] args) {
        System.out.println("=== ỨNG DỤNG CHAT CONSOLE ===\n");

        while (true) {
            System.out.print("Nhập tên người gửi (hoặc 'exit' để thoát): ");
            String sender = scanner.nextLine().trim();

            if (sender.equalsIgnoreCase("exit")) {
                System.out.println("Đã thoát chương trình.");
                break;
            }

            if (sender.isEmpty()) {
                System.out.println("Tên người gửi không được để trống!");
                continue;
            }

            System.out.print("Nhập nội dung tin nhắn: ");
            String content = scanner.nextLine().trim();

            if (content.isEmpty()) {
                System.out.println("Nội dung không được để trống!");
                continue;
            }

            Message msg = new Message(sender, content);
            messages.add(msg);
            System.out.println("Tin nhắn đã được gửi!\n");

            while (true) {
                System.out.println("Nhập 'history' để xem lịch sử, hoặc 'filter' để lọc theo người gửi, hoặc 'date' để lọc theo ngày:");
                String command = scanner.nextLine().trim().toLowerCase();

                if (command.equals("history")) {
                    showHistory();
                } else if (command.equals("filter")) {
                    filterBySender();
                } else if (command.equals("date")) {
                    filterByDate();
                } else if (command.equals("exit")) {
                    break;
                } else {
                    System.out.println("Lệnh không hợp lệ! Vui lòng nhập lại.");
                }
            }
        }
        scanner.close();
    }

    private static void showHistory() {
        if (messages.isEmpty()) {
            System.out.println("Chưa có tin nhắn nào.");
            return;
        }
        System.out.println("\nLịch sử chat:");
        for (Message m : messages) {
            System.out.println(m);
        }
    }

    private static void filterBySender() {
        System.out.print("Nhập tên người gửi để lọc: ");
        String sender = scanner.nextLine().trim();

        List<Message> filtered = messages.stream()
                .filter(m -> m.getSender().equalsIgnoreCase(sender))
                .collect(Collectors.toList());

        if (filtered.isEmpty()) {
            System.out.println("Không tìm thấy tin nhắn từ " + sender);
        } else {
            System.out.println("Tin nhắn từ " + sender + ":");
            for (Message m : filtered) {
                System.out.println(m);
            }
        }
    }

    private static void filterByDate() {
        System.out.print("Nhập ngày (dd-MM-yyyy): ");
        String dateStr = scanner.nextLine().trim();

        try {
            LocalDate date = LocalDate.parse(dateStr, dateFormatter);

            List<Message> filtered = messages.stream()
                    .filter(m -> m.getTimestamp().toLocalDate().equals(date))
                    .collect(Collectors.toList());

            if (filtered.isEmpty()) {
                System.out.println("Không có tin nhắn nào trong ngày " + dateStr);
            } else {
                System.out.println("Tin nhắn trong ngày " + dateStr + ":");
                for (Message m : filtered) {
                    System.out.println(m);
                }
            }
        } catch (Exception e) {
            System.out.println("Định dạng ngày không hợp lệ! Vui lòng nhập theo dd-MM-yyyy");
        }
    }
}