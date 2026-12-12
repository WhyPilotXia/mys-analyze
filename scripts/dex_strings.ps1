# 从 dex 中提取包含关键字的字符串（简单 strings 实现）
param([string]$Dex, [string]$Out)
$bytes = [System.IO.File]::ReadAllBytes($Dex)
$sb = New-Object System.Text.StringBuilder
$results = New-Object System.Collections.Generic.List[string]
$keywords = @("mihoyo.com/account", "miyoushe.com/account", "QRLogin", "loginByPassword",
              "BySToken", "token_types", "login_platform", "getTokenBy", "x-rpc-",
              "ActionTicket", "aigis")
for ($i = 0; $i -lt $bytes.Length; $i++) {
    $b = $bytes[$i]
    if ($b -ge 0x20 -and $b -lt 0x7F) {
        [void]$sb.Append([char]$b)
    } else {
        if ($sb.Length -ge 6) {
            $s = $sb.ToString()
            foreach ($k in $keywords) {
                if ($s.Contains($k)) { $results.Add($s); break }
            }
        }
        [void]$sb.Clear()
    }
}
$results | Sort-Object -Unique | Set-Content $Out -Encoding UTF8
"extracted $($results.Count) strings -> $Out"
