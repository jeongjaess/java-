// 연차 신청
public class LeaveRequest {
    private int days;
    private boolean approved;
    private int requestId;

    public LeaveRequest(int days) {
        this.days = days;
        this.approved = false;
    }

    public int getRequestId() {
        return requestId + 1;
    }

    // 신청한 연차 일수 조회
    public int getDays() {
        return days;
    }

    // 신청이 대기 중인지 확인
    public boolean isPending() {
        return approved == false;
    }

    // 신청 상태를 승인으로 변경
    public void approve() {
        approved = true;
    }
}
