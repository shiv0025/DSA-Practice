class Solution {
    public boolean canAliceWin(int n) {
    //     int count = 0 ; 
    //    while(n > 0){
    //     n -= 10;
    //     count++;
    //    } 
    //    if(count%2 == 0 && count == 0){
    //       return true;
    //    }else{
    //     return false;
    //    }
    // if(n >= 10){
    //   return  true;
    // }else{
    //     return false;
    // }
    int count = 10;
    int alice = 0 ; 
    int bob = 0 ;
    while(n > 0){
        if(n >= count){
       n -= count;
       if(count % 2 == 0){
      alice++;
       }else if (count % 2 != 0) {
        bob++;
       }else{
        continue;
       }
       count--;
        }else{
            break;
        }
    }
    if(alice > bob){
        return true;
    }else {
        return false;
    }
    }
}