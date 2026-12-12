# 在各 classesN.dex 中定位登录相关字符串，确定登录代码所在 dex
$dir = "E:\git包\mys-analyze\apk-unzipped"
$needles = @(
    "queryQRLoginStatus",
    "createQRLogin",
    "getCookieAccountInfoBySToken",
    "getLTokenBySToken",
    "loginByPassword",
    "ma-cn-passport",
    "token_types",
    "getTokenBySToken",
    "login_platform"
) | ForEach-Object { [System.Text.Encoding]::UTF8.GetBytes($_) }
$names = @(
    "queryQRLoginStatus",
    "createQRLogin",
    "getCookieAccountInfoBySToken",
    "getLTokenBySToken",
    "loginByPassword",
    "ma-cn-passport",
    "token_types",
    "getTokenBySToken",
    "login_platform"
)

Get-ChildItem $dir -Filter "classes*.dex" | ForEach-Object {
    $bytes = [System.IO.File]::ReadAllBytes($_.FullName)
    $hits = @()
    for ($i = 0; $i -lt $needles.Count; $i++) {
        $n = $needles[$i]
        $found = $false
        for ($j = 0; $j -le $bytes.Length - $n.Length; $j += 4096) {
            # 粗扫: 块级比较
            $seg = New-Object byte[] ([Math]::Min(4096 + $n.Length, $bytes.Length - $j))
            [Array]::Copy($bytes, $j, $seg, 0, $seg.Length)
            $txt = [System.Text.Encoding]::UTF8.GetString($seg)
            if ($txt.Contains($names[$i])) { $found = $true; break }
        }
        if ($found) { $hits += $names[$i] }
    }
    if ($hits.Count -gt 0) { "{0}: {1}" -f $_.Name, ($hits -join ", ") }
}
