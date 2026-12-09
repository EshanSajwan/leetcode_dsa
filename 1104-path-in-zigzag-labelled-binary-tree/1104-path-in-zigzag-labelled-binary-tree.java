class Solution {
    public List<Integer> pathInZigZagTree(int label) {
        int l = 1 , r = 1 , lvl = 1;
        while(!(label >= l && label <= r)){
            l = l * 2;
            r = r * 2 + 1;
            lvl++;
        }
        List<Integer> al = new ArrayList<>();
        // al.add(label);
        // label = label % 2 == 0 ? label / 2 : (label - 1) / 2;
        // l /= 2;
        // r = (r - 1) / 2;
        // lvl--;
        if(lvl % 2 == 0) label = l + r - label;
        while(lvl > 0){
            if(lvl % 2 == 0) al.add(l + r - label);
            else al.add(label);
            label = label % 2 == 0 ? label / 2 : (label - 1) / 2;
            l /= 2;
            r = (r - 1) / 2;
            lvl--;
        }
        Collections.reverse(al);
        return al;
    }
}