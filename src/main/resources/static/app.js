// app.js

function parseNumberList(text) {
  // allow commas, whitespace, newlines
  return text
    .split(/[\s,]+/)
    .filter((s) => s.length > 0)
    .map((s) => {
      const n = Number(s);
      if (!Number.isFinite(n)) {
        throw new Error(`Invalid number: ${s}`);
      }
      return n;
    });
}

function clearUI() {
  document.getElementById("error").textContent = "";
  document.getElementById("result").innerHTML = "";
}

function showError(msg) {
  document.getElementById("error").textContent = msg;
}

function renderEquities(stacks, equities) {
  const total = equities.reduce((a, b) => a + b, 0);

  const rows = equities
    .map((eq, i) => {
      const eqRounded = Number(eq).toFixed(2); // display-rounded
      const pct =
        total === 0 ? 0 : ((eq / total) * 100).toFixed(2);

      return `
        <tr>
          <td>Player ${i + 1}</td>
          <td>${stacks[i]}</td>
          <td>${eqRounded}$</td>
          <td>${pct}%</td>
        </tr>
      `;
    })
    .join("");

  return `
    <table>
      <thead>
        <tr>
          <th>Player</th>
          <th>Stack</th>
          <th>Equity</th>
          <th>%</th>
        </tr>
      </thead>
      <tbody>
        ${rows}
      </tbody>
    </table>
  `;
}


document.getElementById("calcBtn").addEventListener("click", async () => {
  clearUI();

  const stacks = parseNumberList(document.getElementById("stacks").value).map((x) =>
    Math.trunc(x)
  );
  const payouts = parseNumberList(document.getElementById("payouts").value);

  const payload = { stacks, payouts };

  try {
    const res = await fetch("/api/v1/icm/calculate", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload),
    });

    const text = await res.text();
    let data;
    try {
      data = JSON.parse(text);
    } catch {
      data = text;
    }

    if (!res.ok) {
      showError(
        `HTTP ${res.status}\n` +
          (typeof data === "string" ? data : JSON.stringify(data, null, 2))
      );
      return;
    }

    const equities = data?.equities ?? [];
    document.getElementById("result").innerHTML = renderEquities(stacks, equities);
  } catch (e) {
    showError(String(e));
  }
});
