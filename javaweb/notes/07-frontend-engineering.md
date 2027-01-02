# 第七章 前端工程化

## 一、前端工程化开篇

### 1.1 什么是前端工程化

> `前端工程化`是使用`软件工程的方法`来`单独`解决`前端`的开发流程中`模块化、组件化、规范化、自动化`的问题,其主要目的为了提高效率和降低成本。

### 1.2 前端工程化实现技术栈

> 前端工程化实现的技术栈有很多,我们采用ES6+nodejs+npm+Vite+VUE3+router+pinia+axios+Element-plus组合来实现

+ ECMAScript6 VUE3中大量使用ES6语法
+ Nodejs 前端项目运行环境
+ npm 依赖下载工具
+ vite 前端项目构建工具
+ VUE3 优秀的渐进式前端框架
+ router 通过路由实现页面切换
+ pinia 通过状态管理实现组件数据传递
+ axios ajax异步请求封装技术实现前后端数据交互
+ Element-plus 可以提供丰富的快速构建网页的组件仓库

## 二、ECMA6Script

### 2.1. es6的介绍

> ECMAScript 6，简称ES6，是**JavaScript**语言的一次重大更新。它于**2015
**年发布，是原来的ECMAScript标准的第六个版本。ES6带来了大量的新特性，包括箭头函数、模板字符串、let和const关键字、解构、默认参数值、模块系统等等，大大提升了JavaScript的开发体验。
`由于VUE3中大量使用了ES6的语法,所以ES6成为了学习VUE3的门槛之一`
> ES6对JavaScript的改进在以下几个方面：

1. 更加简洁：ES6引入了一些新的语法，如箭头函数、类和模板字符串等，使代码更加简洁易懂。
2. 更强大的功能：ES6引入了一些新的API、解构语法和迭代器等功能，从而使得JavaScript更加强大。
3. 更好的适用性：ES6引入的模块化功能为JavaScript代码的组织和管理提供了更好的方式，不仅提高了程序的可维护性，还让JavaScript更方便地应用于大型的应用程序。

> 总的来说，ES6在提高JavaScript的核心语言特性和功能方面取得了很大的进展。由于ES6已经成为了JavaScript的标准，它的大多数新特性都已被现在浏览器所支持，因此现在可以放心地使用ES6来开发前端应用程序。

**历史版本：**

| 标准版本    | 发布时间    | 新特性                                                |
|---------|---------|----------------------------------------------------|
| ES1     | 1997年   | 第一版 ECMAScript                                     |
| ES2     | 1998年   | 引入setter和getter函数，增加了try/catch，switch语句允许字符串       |
| ES3     | 1999年   | 引入了正则表达式和更好的字符串处理                                  |
| ES4     | 取消      | 取消，部分特性被ES3.1和ES5继承                                |
| ES5     | 2009年   | Object.defineProperty，JSON，严格模式，数组新增方法等            |
| ES5.1   | 2011年   | 对ES5做了一些勘误和例行修订                                    |
| `ES6`   | `2015年` | `箭头函数、模板字符串、解构、let和const关键字、类、模块系统等`               |
| ES2016  | 2016年   | 数组.includes，指数操作符（\*\*），Array.prototype.fill等      |
| ES2017  | 2017年   | 异步函数async/await，Object.values/Object.entries，字符串填充 |
| ES2018  | 2018年   | 正则表达式命名捕获组，几个有用的对象方法，异步迭代器等                        |
| ES2019  | 2019年   | Array.prototype.{flat,flatMap}，Object.fromEntries等 |
| ES2020  | 2020年   | BigInt、动态导入、可选链操作符、空位合并操作符                         |
| ES2021  | 2021年   | String.prototype.replaceAll，逻辑赋值运算符，Promise.any等   |
| ... ... |         |                                                    |

### 2.2 es6的变量和模板字符串

> ES6 新增了`let`和`const`，用来声明变量,使用的细节上也存在诸多差异

+ const和var的差异

  1、新增const和let类似，只是const定义的变量不能修改

  2、并不是变量的值不得改动，而是变量指向的那个内存地址所保存的数据不得改动。

> 模板字符串（template string）是增强版的字符串，用反引号（`）标识

1、字符串中可以出现换行符

2、可以使用 ${xxx} 形式输出变量和拼接变量

示例代码：[01-let-and-const.html](../phase07-es6/src/main/resources/01-let-and-const.html)

### 2.3 es6的解构表达式

> ES6 的解构赋值是一种方便的语法，可以快速将数组或对象中的值拆分并赋值给变量。解构赋值的语法使用花括号 `{}` 表示对象，方括号
`[]` 表示数组。通过解构赋值，函数更方便进行参数接受等！

+ ES6 解构赋值让变量的初始化更加简单和便捷。通过解构赋值，我们可以访问到对象中的属性，并将其赋值给对应的变量，从而提高代码的可读性和可维护性。

示例代码：[02-destructuring.html](../phase07-es6/src/main/resources/02-destructuring.html)

### 2.4 es6的箭头函数

> ES6 允许使用“箭头” 义函数。语法类似Java中的Lambda表达式

#### 2.4.1 声明和特点

示例代码：[03-arrow-functions.html](../phase07-es6/src/main/resources/03-arrow-functions.html)

#### 2.4.2 实践和应用场景

示例代码：[04-arrow-function-practice.html](../phase07-es6/src/main/resources/04-arrow-function-practice.html)
