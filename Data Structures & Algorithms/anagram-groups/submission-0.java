class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> mapa = new HashMap<>();
        for (String s : strs) {
            char[] letras = s.toCharArray();
            Arrays.sort(letras);
            String clave = new String(letras);

            if (!mapa.containsKey(clave)) {
                mapa.put(clave, new ArrayList<>());
            }

            mapa.get(clave).add(s);
        }

        return new ArrayList<>(mapa.values());
    
    }
}
