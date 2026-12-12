void main() throws IOException {
  String input = Files.readString(Path.of("input.txt")).trim();
  String pattern = "roygbv";
  int curPos = 0;
  long totalDist = 0;

  for (int i = 0; i < input.length(); i++) {
    char trgtColor = input.charAt(i);
    int trgtPos = pattern.indexOf(trgtColor);

    if (trgtPos == -1)
      continue;
    int dist = trgtPos - curPos;
    if (dist <= 0)
      dist += 6;

    totalDist += dist;
    curPos = trgtPos;
  }

  IO.println(totalDist);
}
