function isPrime(n){
    if(n==0 || n<0 || n==1){
      return false;
    }
    for(i=2;i<n;i++){
      if(n%i===0){
        return false
      }
    }
    return true
}

let num = 49;
result = isPrime(num);
console.log(result);