/**
 * 火车站失物招领管理系统 - 公共JS
 */

// 显示消息提示
function showMessage(message, type) {
    type = type || 'success';
    var alertDiv = document.createElement('div');
    alertDiv.className = 'alert alert-' + type;
    alertDiv.style.cssText = 'position:fixed;top:80px;left:50%;transform:translateX(-50%);z-index:9999;min-width:300px;text-align:center;';
    alertDiv.textContent = message;
    document.body.appendChild(alertDiv);
    
    setTimeout(function() {
        alertDiv.remove();
    }, 3000);
}

// 确认对话框
function confirmAction(message, callback) {
    if (confirm(message)) {
        callback();
    }
}

// AJAX POST请求
function ajaxPost(url, data, successCallback, errorCallback) {
    var xhr = new XMLHttpRequest();
    xhr.open('POST', url, true);
    xhr.setRequestHeader('Content-Type', 'application/x-www-form-urlencoded');
    
    xhr.onreadystatechange = function() {
        if (xhr.readyState === 4) {
            if (xhr.status === 200) {
                var response = JSON.parse(xhr.responseText);
                if (response.code === 200) {
                    if (successCallback) successCallback(response);
                } else {
                    showMessage(response.message, 'danger');
                    if (errorCallback) errorCallback(response);
                }
            } else {
                showMessage('请求失败，请稍后重试', 'danger');
            }
        }
    };
    
    // 转换数据格式
    var params = [];
    for (var key in data) {
        if (data.hasOwnProperty(key) && data[key] !== null && data[key] !== undefined) {
            params.push(encodeURIComponent(key) + '=' + encodeURIComponent(data[key]));
        }
    }
    
    xhr.send(params.join('&'));
}

// 表单序列化
function serializeForm(form) {
    var data = {};
    var elements = form.elements;
    for (var i = 0; i < elements.length; i++) {
        var element = elements[i];
        if (element.name && !element.disabled) {
            if (element.type === 'checkbox') {
                data[element.name] = element.checked ? 1 : 0;
            } else if (element.type !== 'file') {
                data[element.name] = element.value;
            }
        }
    }
    return data;
}

// 表单提交（带文件）
function submitFormWithFile(form, url, successCallback) {
    var formData = new FormData(form);
    var xhr = new XMLHttpRequest();
    xhr.open('POST', url, true);
    
    xhr.onreadystatechange = function() {
        if (xhr.readyState === 4) {
            if (xhr.status === 200) {
                var response = JSON.parse(xhr.responseText);
                if (response.code === 200) {
                    showMessage(response.message, 'success');
                    if (successCallback) successCallback(response);
                } else {
                    showMessage(response.message, 'danger');
                }
            } else {
                showMessage('请求失败，请稍后重试', 'danger');
            }
        }
    };
    
    xhr.send(formData);
}

// 删除操作
function deleteItem(url, successCallback) {
    confirmAction('确定要删除吗？此操作不可恢复。', function() {
        ajaxPost(url, {}, function(response) {
            showMessage(response.message, 'success');
            if (successCallback) {
                successCallback();
            } else {
                location.reload();
            }
        });
    });
}

// 更新状态
function updateStatus(url, id, status, successCallback) {
    ajaxPost(url, {id: id, status: status}, function(response) {
        showMessage(response.message, 'success');
        if (successCallback) {
            successCallback();
        } else {
            location.reload();
        }
    });
}

// 打开模态框
function openModal(modalId) {
    document.getElementById(modalId).classList.add('show');
}

// 关闭模态框
function closeModal(modalId) {
    document.getElementById(modalId).classList.remove('show');
}

// 格式化日期
function formatDate(dateStr) {
    if (!dateStr) return '';
    var date = new Date(dateStr);
    var year = date.getFullYear();
    var month = ('0' + (date.getMonth() + 1)).slice(-2);
    var day = ('0' + date.getDate()).slice(-2);
    return year + '-' + month + '-' + day;
}

// 格式化日期时间
function formatDateTime(dateStr) {
    if (!dateStr) return '';
    var date = new Date(dateStr);
    var year = date.getFullYear();
    var month = ('0' + (date.getMonth() + 1)).slice(-2);
    var day = ('0' + date.getDate()).slice(-2);
    var hour = ('0' + date.getHours()).slice(-2);
    var minute = ('0' + date.getMinutes()).slice(-2);
    return year + '-' + month + '-' + day + ' ' + hour + ':' + minute;
}

// 页面加载完成
document.addEventListener('DOMContentLoaded', function() {
    // 高亮当前菜单
    var currentPath = window.location.pathname;
    var menuLinks = document.querySelectorAll('.sidebar-menu a, .navbar-nav a');
    menuLinks.forEach(function(link) {
        if (link.getAttribute('href') === currentPath) {
            link.classList.add('active');
        }
    });
});


// 加载地点导航（侧边栏）
function loadLocationNav() {
    var navContainer = document.getElementById('locationNav');
    if (!navContainer) return;
    
    var xhr = new XMLHttpRequest();
    xhr.open('GET', '/location/enabled', true);
    xhr.onreadystatechange = function() {
        if (xhr.readyState === 4 && xhr.status === 200) {
            var response = JSON.parse(xhr.responseText);
            if (response.code === 200) {
                renderLocationNav(response.data, navContainer);
            }
        }
    };
    xhr.send();
}

// 渲染地点导航（简化版，不分组）
function renderLocationNav(locations, container) {
    var html = '<div class="location-nav-title">📍 按地点查看</div>';
    html += '<ul class="location-list">';
    
    if (locations && locations.length > 0) {
        for (var i = 0; i < locations.length; i++) {
            var loc = locations[i];
            html += '<li class="location-item">';
            html += '<a href="/found/list?locationId=' + loc.id + '">' + loc.name + '</a>';
            html += '</li>';
        }
    } else {
        html += '<li class="location-empty">暂无地点</li>';
    }
    
    html += '</ul>';
    container.innerHTML = html;
}

// 页面加载时自动加载地点导航
document.addEventListener('DOMContentLoaded', function() {
    loadLocationNav();
});
