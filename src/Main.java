void main() {
    Scanner input = new Scanner(System.in);
    String x1, x2;
    int y1=0,y2=0;
    Boolean approvelInput = false;
    while (!approvelInput) {
        System.out.println("Podaj pierwszą liczbę: ");
        y1 = getInput(x1 = input.nextLine());
        System.out.println("Podaj drugą liczbę: ");
        y2 = getInput(x2 = input.nextLine());
        approvelInput = true;
    }
    System.out.println("Największy wspólny dzielnik to: "+nwd(y1,y2));
}
public int nwd(int yy1, int yy2) {
    while (yy1 != yy2) {
        if (yy1 > yy2) {
            yy1=yy1-yy2;
        }else{
            yy2=yy2-yy1;
        }
    }
    return yy1;
}
public int getInput(String inpt) {
    Scanner s = new Scanner(System.in);
    while (true) {
        if (isNumeric(inpt)) {
            break;
        }
        System.out.println("Podaj liczbę albo liczbę większą niż zero: ");
        inpt = s.nextLine();
    }
    return Integer.parseInt(inpt);
}

public boolean isNumeric(String str) {
    if (str == null) {
        return false;
    }
    try {
        int x = Integer.parseInt(str);
        if (x <= 0) {
            return false;
        }
        Integer.parseInt(str);
        return true;
    } catch (NumberFormatException e) {
        return false;
    }
}