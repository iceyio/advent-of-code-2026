void main() throws IOException {
  String input = Files.readString(Path.of("input.txt")).trim();
  String pattern = "roygbv";
  int curPos = 0;
  long totalDist = 0;
  int[] counts = new int[6];
  int rem = 0;

  for (int i = 0; i < input.length(); i++) {
    char trgtColor = input.charAt(i);
    int trgtPos = pattern.indexOf(trgtColor);

    if (trgtPos == -1)
      continue;
    counts[trgtPos]++;
    rem++;
  }

  while (rem > 0) {
    for (int dist = 6; dist >= 1; dist--) {
      int nxtPos = (curPos + dist) % 6;
      if (counts[nxtPos] == 0)
        continue;

      counts[nxtPos]--;
      rem--;
      totalDist += dist;
      curPos = nxtPos;
      break;
    }
  }

  IO.println(totalDist);
}
