class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> mp=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            mp.put(ch,mp.getOrDefault(ch,0)+1);
        }
        ArrayList<Integer> list=new ArrayList<>(mp.values());
        Collections.sort(list);

        int delete=0;
        for(int i=0;i<list.size()-k;i++){
            delete+=list.get(i);
        }
        return delete;
    }
}