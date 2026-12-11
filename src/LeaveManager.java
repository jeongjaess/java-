// 연차 관리
public class LeaveManager {
    private int approvedDays = 0;

    // 남은 연차를 확인하고 승인
    public void approveRequest(LeaveRequest request, Employee employee) {
        if (request.isPending() == false) {
            System.out.println("이미 승인한 신청입니다.");
            return;
        }

        if (request.getDays() > getRemainingDays(employee)) {
            System.out.println("남은 연차가 부족합니다.");
            return;
        }

        request.approve();
        approvedDays = approvedDays + request.getDays();
    }

    // 남은 연차 조회
    public int getRemainingDays(Employee employee) {
        return employee.remainingDays(approvedDays);
    }

    // 파일에서 직원과 신청 목록 불러오기
    public void loadData() {
    }

    // 직원과 신청 목록을 파일에 저장
    public void saveData() {
    }
}
