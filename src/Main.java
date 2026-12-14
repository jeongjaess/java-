// 연차 신청·승인 시연
public class Main {
    public static void main(String[] args) {

        Employee employee = new Employee("1001", "홍길동", 10);
        LeaveManager manager = new LeaveManager();
        LeaveRequest request = new LeaveRequest(3);


        int requestNum;
        requestNum = request.getRequestId();

        int getDays;
        getDays = request.getDays();

        boolean approveRequest;
        approveRequest = request.isPending();
        String stand = "";
        if (approveRequest == true) {
            stand = "대기";
        }
        else
            stand = "승인";

        System.out.println("신청번호 " + requestNum + "번");
        System.out.println("신청 일수 " + getDays + "일");
        System.out.println("신청상태 " + stand);

        boolean requestStand;
        requestStand = manager.approveRequest(request, employee);
        if (requestStand == true) {
            stand = "승인";
        }
        else
            stand = "거절";

        int remainingDays;
        remainingDays = manager.getRemainingDays(employee);

        int usedDays;
        usedDays = manager.getUsedDays();


        System.out.println("\n신청상태 " + stand);
        System.out.println("남은 연차 " + remainingDays + "일");
        System.out.println("사용한 총 연차 " + usedDays + "일");


    }
}
