void main() throws IOException {
  var lines = Files.readAllLines(Path.of("input.txt"));
  long total = 0;

  for (String line : lines) {
    if (line.isBlank())
      continue;

    String code = line.trim();
    for (int p = 1; p <= code.length(); p++) {
      if (isTrue(code, p)) {
        total += p;
        break;
      }
    }
  }

  IO.println(total);
}

boolean isTrue(String code, int p) {
  char[] pat = new char[p];

  for (int i = 0; i < code.length(); i++) {
    char c = code.charAt(i);
    if (c == '?')
      continue;

    int slot = i % p;
    if (pat[slot] == 0) {
      pat[slot] = c;
    } else if (pat[slot] != c) {
      return false;
    }
  }

  return true;
}
