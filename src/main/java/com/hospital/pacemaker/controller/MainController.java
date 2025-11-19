package com.hospital.pacemaker.controller;

import com.hospital.pacemaker.model.DeviceData;
import com.hospital.pacemaker.service.DeviceService;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * 主界面控制器
 */
public class MainController implements Initializable {

    @FXML
    private TextField portField;

    @FXML
    private TextField patientIdField;

    @FXML
    private TextField patientNameField;

    @FXML
    private TextField patientAgeField;

    @FXML
    private TableView<DeviceData> dataTable;

    @FXML
    private TableColumn<DeviceData, String> paramNameColumn;

    @FXML
    private TableColumn<DeviceData, String> currentValueColumn;

    @FXML
    private TableColumn<DeviceData, String> unitColumn;

    @FXML
    private TableColumn<DeviceData, String> descriptionColumn;

    @FXML
    private TextArea explanationArea;

    private DeviceService deviceService;
    private ObservableList<DeviceData> dataObservableList;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // 初始化设备服务
        deviceService = new DeviceService();

        // 初始化表格列
        paramNameColumn.setCellValueFactory(new PropertyValueFactory<>("paramName"));
        currentValueColumn.setCellValueFactory(new PropertyValueFactory<>("currentValue"));
        unitColumn.setCellValueFactory(new PropertyValueFactory<>("unit"));
        descriptionColumn.setCellValueFactory(new PropertyValueFactory<>("description"));

        // 初始化数据列表
        dataObservableList = FXCollections.observableArrayList();
        dataTable.setItems(dataObservableList);

        // 添加监听器，当数据发生变化时更新解释
        dataObservableList.addListener((ListChangeListener<DeviceData>) change -> {
            updateDataExplanation();
        });

        // 添加示例数据
        // addSampleData(); // 先注释掉示例数据，通过读取按钮加载
    }

    /**
     * 处理连接按钮点击事件
     */
    @FXML
    private void handleConnect(ActionEvent event) {
        String port = portField.getText();
        if (port.isEmpty()) {
            showAlert("错误", "请输入端口名称");
            return;
        }

        // 尝试连接设备
        boolean connected = deviceService.connectToDevice(port);
        if (connected) {
            showAlert("成功", "已连接到设备: " + port);
        } else {
            showAlert("失败", "无法连接到设备: " + port);
        }
    }

    /**
     * 处理断开连接按钮点击事件
     */
    @FXML
    private void handleDisconnect(ActionEvent event) {
        deviceService.disconnect();
        showAlert("信息", "设备已断开连接");
    }

    /**
     * 处理读取设备数据按钮点击事件
     */
    @FXML
    private void handleReadData(ActionEvent event) {
        // 清空现有数据
        dataObservableList.clear();

        // 模拟从设备读取数据
        // 在实际应用中，这里会调用真正的设备通信方法
        dataObservableList.addAll(deviceService.readDeviceData());

        showAlert("成功", "已从设备读取数据");
    }

    /**
     * 处理写入设备数据按钮点击事件
     */
    @FXML
    private void handleWriteData(ActionEvent event) {
        // 在实际应用中，这里会将界面上的数据写入设备
        showAlert("信息", "数据已写入设备");
    }

    /**
     * 处理保存患者数据按钮点击事件
     */
    @FXML
    private void handleSavePatientData(ActionEvent event) {
        String patientId = patientIdField.getText();
        String patientName = patientNameField.getText();
        String patientAge = patientAgeField.getText();

        if (patientId.isEmpty() || patientName.isEmpty() || patientAge.isEmpty()) {
            showAlert("错误", "请填写完整的患者信息");
            return;
        }

        // 在实际应用中，这里会保存患者数据到数据库
        showAlert("成功", "患者数据已保存\nID: " + patientId + "\n姓名: " + patientName + "\n年龄: " + patientAge);
    }

    /**
     * 处理导出报告按钮点击事件
     */
    @FXML
    private void handleExportReport(ActionEvent event) {
        // 在实际应用中，这里会生成并导出报告
        showAlert("信息", "报告已导出至默认目录");
    }

    /**
     * 更新数据解释区域
     */
    private void updateDataExplanation() {
        if (dataObservableList.isEmpty()) {
            explanationArea.setText("暂无数据可解释。\n请先读取设备数据。");
            return;
        }

        StringBuilder explanation = new StringBuilder();
        explanation.append("心脏起搏器数据分析报告\n");
        explanation.append("========================\n\n");

        for (DeviceData data : dataObservableList) {
            explanation.append("参数名称: ").append(data.getParamName()).append("\n");
            explanation.append("当前值: ").append(data.getCurrentValue()).append(" ").append(data.getUnit()).append("\n");
            explanation.append("参数说明: ").append(data.getDescription()).append("\n");
            
            // 根据参数名称提供解释
            String paramName = data.getParamName();
            String currentValue = data.getCurrentValue();
            
            try {
                if ("基础频率".equals(paramName)) {
                    int value = Integer.parseInt(currentValue);
                    if (value >= 60 && value <= 100) {
                        explanation.append("分析结果: 正常范围 (60-100 bpm)\n");
                    } else if (value < 60) {
                        explanation.append("分析结果: 过缓 (低于60 bpm)，可能需要调整\n");
                    } else {
                        explanation.append("分析结果: 过速 (高于100 bpm)，可能需要调整\n");
                    }
                } else if ("最大频率".equals(paramName)) {
                    int value = Integer.parseInt(currentValue);
                    if (value >= 100 && value <= 150) {
                        explanation.append("分析结果: 正常范围 (100-150 bpm)\n");
                    } else if (value < 100) {
                        explanation.append("分析结果: 设置过低，可能影响运动时的心率响应\n");
                    } else {
                        explanation.append("分析结果: 设置过高，需注意安全性\n");
                    }
                } else if ("感知灵敏度".equals(paramName)) {
                    double value = Double.parseDouble(currentValue);
                    if (value >= 1.0 && value <= 3.0) {
                        explanation.append("分析结果: 正常范围 (1.0-3.0 mV)\n");
                    } else if (value < 1.0) {
                        explanation.append("分析结果: 过于敏感，可能误感知肌肉活动\n");
                    } else {
                        explanation.append("分析结果: 不够敏感，可能无法感知心脏活动\n");
                    }
                } else if ("脉冲宽度".equals(paramName)) {
                    double value = Double.parseDouble(currentValue);
                    if (value >= 0.2 && value <= 1.0) {
                        explanation.append("分析结果: 正常范围 (0.2-1.0 ms)\n");
                    } else if (value < 0.2) {
                        explanation.append("分析结果: 脉冲过窄，可能无法有效刺激心肌\n");
                    } else {
                        explanation.append("分析结果: 脉冲过宽，可能消耗更多电池能量\n");
                    }
                } else if ("电池电压".equals(paramName)) {
                    double value = Double.parseDouble(currentValue);
                    if (value >= 2.5) {
                        explanation.append("分析结果: 电池电量充足 (≥2.5V)\n");
                    } else {
                        explanation.append("分析结果: 电池电量不足 (<2.5V)，建议更换\n");
                    }
                }
            } catch (NumberFormatException e) {
                explanation.append("分析结果: 无法解析数值\n");
            }
            
            explanation.append("\n");
        }

        explanation.append("注意事项:\n");
        explanation.append("1. 所有参数调整必须由专业医生操作\n");
        explanation.append("2. 调整后需要观察患者反应\n");
        explanation.append("3. 定期检查设备工作状态\n");

        explanationArea.setText(explanation.toString());
    }

    /**
     * 显示警告对话框
     *
     * @param title   标题
     * @param message 消息内容
     */
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}