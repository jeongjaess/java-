// 연차 관리
public class LeaveManager {
    private int approvedDays = 0;

    // 신청 일수와 남은 연차를 확인하고 승인
    public boolean approveRequest(LeaveRequest request, Employee employee) {
        if (request.isPending() == false) {
            System.out.println("이미 승인한 신청입니다.");
            return false;
        }

        int days = request.getDays();
        if (days <= 0) {
            System.out.println("연차는 1일 이상 신청해야 합니다.");
            return false;
        }

        if (days > getRemainingDays(employee)) {
            System.out.println("남은 연차가 부족합니다.");
            return false;
        }

        request.approve();
        approvedDays = approvedDays + days;
        return true;
    }

    // 사용한 연차 합계 조회
    public int getUsedDays() {
        return approvedDays;
    }

    // 남은 연차 조회
    public int getRemainingDays(Employee employee) {
        int days;
        days = employee.remainingDays(approvedDays);
        return days;
    }
}
