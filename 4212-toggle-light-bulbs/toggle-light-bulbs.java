class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> st=new HashSet<>();
        for(int bulb:bulbs){
            if(st.contains(bulb)){
                st.remove(bulb);
            }
            else st.add(bulb);
        }

        List<Integer> ans=new ArrayList<>(st);
        Collections.sort(ans);
        return ans;
    }
}