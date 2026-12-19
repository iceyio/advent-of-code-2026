void main() throws IOException {
  var lines = Files.readAllLines(Path.of("input.txt"));
  var grid = new ArrayList<String>();
  for (String line : lines) {
    if (!line.isBlank())
      grid.add(line.trim());
  }

  int rows = grid.size();
  int cols = grid.get(0).length();
  long count = 0;

  for (int r = 0; r < rows; r++) {
    for (int c = 0; c < cols; c++) {
      if (grid.get(r).charAt(c) != '#')
        continue;

      for (int size = 1; r + size < rows && c + size < cols; size++) {
        if (grid.get(r).charAt(c + size) != '#')
          continue;
        if (grid.get(r + size).charAt(c) != '#')
          continue;
        if (grid.get(r + size).charAt(c + size) != '#')
          continue;

        count++;
      }
    }
  }

  IO.println(count);
}
