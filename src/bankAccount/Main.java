import bankAccount.BankAccount;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
Scanner scanner = new Scanner(System.in);
BankAccount bankAccount = null;
int pinCode = 1234;
boolean dostup = false;
    while(true){
        System.out.println();
        System.out.println("Бир операцияны танда:");
        menu();
        int choice = scanner.nextInt();
        switch (choice){
            case 1: {
                System.out.println("ФИО жаз:");
                String fio = scanner.next();
                bankAccount = new BankAccount(fio, 0);
                System.out.println("Счет ийгиликтуу ачылды!" + fio);
                break;
            }
            case 2: {
                System.out.println("Аккаунтка кируу учун атынды жаз:");
                String name = scanner.next();
                if(bankAccount != null && bankAccount.ownerName.equalsIgnoreCase(name)){
                    System.out.println("пин код жаз:");
                    int pin = scanner.nextInt();
                    if(pin == pinCode){
                        System.out.println("Ийгиликтуу доступ ачылды!!!");
                        dostup = true;
                        break;
                    }else{
                        System.out.println("Туура эмес пин код!!!");
                        break;
                    }
                }else{
                    System.out.println("Же атын туура эмес же аккаунтун жок!!!");
                }
                break;
            }
            case 3:{
                if(dostup){
                    System.out.println("Канча акча саласын:");
                    double amount = scanner.nextDouble();
                    bankAccount.deposit(amount);
                    bankAccount.printBalance();
                }else {
                    System.out.println("Аккаунтка кир!!!");
                }
                break;
            }
            case 6:
                System.exit(0);
        }
    }
}
public static void menu(){
    System.out.println("""
            1. Счет ачуу
            2. Счетко кируу
            3. Акча салуу
            4. Акча чыгаруу
            5. Балансты текшеруу
            6. Системаны токтотуу
            """);
}
