void main() {
    public int prime(int n){
        for(int i=2; i<=n; i++){
            if(n%i==0){
                if(n==i){
                    return n;
                }
                else{
                    return prime(n+1);
                }
            }
        }
    }
}