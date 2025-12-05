void main() {
    Scanner in = new Scanner(System.in);
    int n = in.nextInt();
    int c=0;
    for (int i = 2; i <= n; i++) {

        if (n % i == 0) {
            c++;
        }

    }
    if (c==1){
        System.out.println("Prime Number");
    }
    else{
        System.out.println("Not Prime Number");
    }
}