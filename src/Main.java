// 연차 신청·승인 시연
public class Main {
    public static void main(String[] args) {
        Employee employee = new Employee(10);
        LeaveManager manager = new LeaveManager(employee);

        System.out.println("처음 연차는 " + manager.getRemainingDays() + "일입니다.");

        manager.submitRequest(3);
        System.out.println("연차 신청 3일");
        System.out.println("승인 전 남은 연차 " + manager.getRemainingDays() + "일 남았습니다.");

        manager.approveRequest();
        System.out.println("연차 승인 3일");
        System.out.println("남은 연차 " + manager.getRemainingDays() + "일 남았습니다.");
    }
}
