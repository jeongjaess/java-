// 상영관 이름 배열
String[] screenTypes = {"일반 2D", "3D 입체", "IMAX", "4DX"};

//기본 티켓 가격 배열
int[] basePrices = {141000, 160000, 221000, 220000};

// 기본 가격 반환
// getBasePrice() 메서드 / selectedScreen을 찾아 해당 인덱스의 기본 가격(prices[i])을 반환
int getBasePrice(int types) {
    return basePrices[types];
}


// 할인/추가 요금
// getTimeOptionPrice(int timeCode) 메서드 / switch문을 사용하여 시간대 번호에 따른 할인/추가 요금을 반환
// 1: 조조 할인 (-3,000원) 2: 프라임 타임/주말 피크 (+2,000원) 3: 심야 할인 (-2,000원) 4: 일반 시간대 (0원) 그 외: `0`원 반환
int getTimeOptionPrice(int timeCode) {
    String option = "";
    switch(timeCode) {
        case 1:
            option = "조조 할인";
            return -3000;
        case 2:
            option = "프라임 타임";
            return 2000;
        case 3:
            option = "심야 할인";
            return -2000;
        case 4:
            option = "일반";
            return -0;
        default: // 그 외: 0원 반환
            return 0;
    }
}

// 가격 계산
// 1인 티켓 가격: 기본 가격 + 옵션 요금
// 총 결제 금액: (기본 가격 + 옵션 요금) * 티켓 매수

// 영수증 출력
// printTicketReceipt(String screenType, String timeOption, int basePrice, int optionPrice, int count)



void main() {
    int selectedScreen = 3;
    int selectedOptionPrice = 2;

    int getPrice = getBasePrice(selectedScreen);
    int getOptionPrice = getTimeOptionPrice(selectedOptionPrice);
    int selectedOptionName = getTimeOptionName(selectedOptionPrice);
}