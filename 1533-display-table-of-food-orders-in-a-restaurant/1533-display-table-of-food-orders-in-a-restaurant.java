class Solution {
    public List<List<String>> displayTable(List<List<String>> orders) {
        List<List<String>> ans =new ArrayList<>();
        TreeMap<String,ArrayList<String>> mp =new TreeMap<>((a,b)->Integer.parseInt(a)-Integer.parseInt(b));
        List<String> pq =new ArrayList<>();
        for(List<String> i:orders){
            String table =i.get(1);
            String order =i.get(2);
            if(!mp.containsKey(table))
                mp.put(table,new ArrayList<>());
            mp.get(table).add(order);

            if(!pq.contains(order)) pq.add(order);
        }
        Collections.sort(pq);

        List<String> str =new ArrayList<String>();
        str.add("Table");
        for(int i=0;i<pq.size();i++)
            str.add(pq.get(i));
        ans.add(str);

        for(String i:mp.keySet()){
            List<String> temp =new ArrayList<String>();
            temp.add(i);
            for(String j:pq){
                int cnt =0;
                while(mp.get(i).contains(j)){
                    cnt++;
                    mp.get(i).remove(j);
                }
                temp.add(""+cnt);
            }
            ans.add(temp);
        }
        return ans;
    }
}