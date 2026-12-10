// 연차 관리
public class LeaveManager {
    private Employee employee;
    private LeaveRequest request;
    private int approvedDays = 0;

    public LeaveManager(Employee employee) {
        this.employee = employee;
    }
    // 연차 일수를 확인하고 신청 등록
    public void submitRequest(int days) {
        request = new LeaveRequest(days);
    }   

    // 대기 상태와 잔여 일수를 확인하고 승인
    public void approveRequest() {
        request.approve();
        approvedDays = request.getDays();
    }

    // 남은 연차 조회
    public int getRemainingDays() {
        return employee.remainingDays(approvedDays);
    }

    // 파일에서 직원과 신청 목록 불러오기
    public void loadData() {
    }

    // 직원과 신청 목록을 파일에 저장
    public void saveData() {
    }
}
