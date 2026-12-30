class Solution {
    public List<List<Integer>> generate(int numRows) {
        ArrayList<ArrayList<Integer>>arr=new ArrayList<>();
        for(int i=0;i<numRows;i++){
            ArrayList<Integer> row = new ArrayList<>();
            for(int j=0;j<=i;j++){
                if(j==0 || j==i){
                    row.add(1);
                }
                else{
                    row.add(arr.get(i-1).get(j-1) + arr.get(i-1).get(j));
                }

            }
            arr.add(row);
        }
        return new ArrayList<List<Integer>>(arr);
    }
}