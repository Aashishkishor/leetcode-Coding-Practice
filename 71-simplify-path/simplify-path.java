class Solution {
    public String simplifyPath(String path) {
        String[] parts = path.split("/");
        List<String> list = new ArrayList<>();

        for (int i = 0; i < parts.length; i++) {
            if (parts[i].equals("") || parts[i].equals(".")) {
                continue;
            }
            if (parts[i].equals("..")) {
                if (list.size() > 0) {
                    list.remove(list.size() - 1);
                }
            } else {
                list.add(parts[i]);
            }
        }

        if (list.size() == 0) {
            return "/";
        }

        String res = "";
        for (int i = 0; i < list.size(); i++) {
            res = res + "/" + list.get(i);
        }

        return res;
    }
}