//71.
//Casual problem have confindence man you have done it once
class Solution {
    public String simplifyPath(String path) {
        String [] arr=path.split("/");
        ArrayList<String> res=new ArrayList<>();
        for(String s:arr){
            if(s.equals(".") || s.isEmpty()){
                continue;
            }
            else if(s.equals("..")){
                if(res.size()>0){
                    res.remove(res.size()-1);   
                    res.remove(res.size()-1);   
                }
            }
            else{
                res.add("/");
                res.add(s);
            }
        }
        if(res.isEmpty()){
            res.add("/");
        }
        StringBuilder str=new StringBuilder();
        for(String s:res){
            str.append(s);
        }
        while(str.length()>1 && str.charAt(str.length()-1)=='/'){
            str.deleteCharAt(str.length()-1);
        }
        return str.toString();
    }
}

//  if(!s.equals("/.") && !s.equals("/..") && !s.equals("/")){
//                 System.out.println(s);
//                 res.add(s);
//             }
