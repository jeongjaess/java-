// 연차 신청·승인 시연
public class Main {
    public static void main(String[] args) {

        Employee employee = new Employee(10);
        LeaveManager manager = new LeaveManager();
        LeaveRequest request = new LeaveRequest(3);

        System.out.println("처음 연차는 " + manager.getRemainingDays(employee) + "일입니다.");
        System.out.println("연차 신청 3일");
        System.out.println("승인 전 남은 연차 " + manager.getRemainingDays(employee) + "일 남았습니다.");

        if (manager.approveRequest(request, employee)) {
            System.out.println("연차 승인 " + request.getDays() + "일");
        }
        System.out.println("남은 연차 " + manager.getRemainingDays(employee) + "일 남았습니다.");
        System.out.println("같은 신청 다시 승인");

        manager.approveRequest(request, employee);
        System.out.println("다시 확인한 남은 연차 " + manager.getRemainingDays(employee) + "일");
        System.out.println("\n연차 신청 8일");

        request = new LeaveRequest(8);
        manager.approveRequest(request, employee);
        System.out.println("남은 연차 " + manager.getRemainingDays(employee) + "일");
        System.out.println("\n연차 신청 2일");

        request = new LeaveRequest(2);
        if (manager.approveRequest(request, employee)) {
            System.out.println("연차 승인 " + request.getDays() + "일");
        }
        System.out.println("남은 연차 " + manager.getRemainingDays(employee) + "일");

        System.out.println("\n연차 신청 0일");
        request = new LeaveRequest(0);
        manager.approveRequest(request, employee);
        System.out.println("남은 연차 " + manager.getRemainingDays(employee) + "일");
    }
}
