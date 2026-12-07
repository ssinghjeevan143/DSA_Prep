class Solution {

    public int compress(char[]chars){
        int index = 0;
        int n = chars.length;

        for(int i = 0; i < n; i++){
            char ch = chars[i];
            int count = 0;

            while(i < n && chars[i] == ch){
                i++;
                count++;
            }
            i--;

            if(count == 1){
                chars[index++] = ch; 
            }else{
                chars[index++] = ch;

                String str = String.valueOf(count);
                for(char digit : str.toCharArray()){
                    chars[index++] = digit;
                }
            }
        }
        
        return index;
    }







    // public int compress(char[] chars) {
    //     int read = 0;
    //     int write = 0;

    //     while(read < chars.length){
    //         char curr = chars[read];
    //         int count = 0;

    //         while(read < chars.length && chars[read] == curr){
    //             count++;
    //             read++;
    //         }
    //         chars[write++] = curr;
    //         if(count > 1){
    //             String str = String.valueOf(count);
    //             for(char ch : str.toCharArray()){
    //                 chars[write++] = ch;
    //             }
    //         }
    //     }
    //     return write;
    // }
}