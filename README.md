# EasyExcel 增强示例

本仓库是对 [EasyExcel](https://github.com/alibaba/easyexcel) 的增强示例，展示了如何使用 EasyExcel 进行 Excel
文件的读写操作，并添加了一些实用功能。

## 功能特性

- [x] 导出到本地文件
- [x] 导出成流下载到前端
- [x] 支持对列头进行国际化翻译
- [x] 导出多个 Sheet 页
- [ ] 导入功能（待实现）

## 快速开始

运行工程后，浏览器打开 [http://localhost:8080](http://localhost:8080)，即可看到示例页面。

| 功能      | 说明                                     |
|---------|----------------------------------------|
| config  | 如果需要将本案例封装成 Spring Boot Starter 组件，请参考 |
| core    | 核心逻辑实现                                 |
| handler | 针对 XxxWriteHandler 的实现，比如自动计算列宽，国际化翻译等 |
| model   | 一些交互使用的数据结构                            |