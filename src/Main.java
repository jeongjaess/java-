// 연차 신청·승인 시연
public class Main {
    public static void main(String[] args) {

        Employee employee = new Employee("1001", "홍길동", 10);
        LeaveManager manager = new LeaveManager();
        LeaveRequest request = new LeaveRequest(3);

        employee.showInfo();
        request = new LeaveRequest(0);
        manager.approveRequest(request, employee);
        System.out.println("남은 연차 " + manager.getRemainingDays(employee) + "일");
        System.out.println("사용한 연차 합계 " + manager.getUsedDays() + "일");
    }
}
