package com.vivox.service;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public class VxClientProxy implements VxClientProxyConstants {
    public static void clear_stats() {
        VxClientProxyJNI.clear_stats();
    }

    public static void destroy_evt(vx_evt_base_t com_vivox_service_vx_evt_base_t) {
        VxClientProxyJNI.destroy_evt(vx_evt_base_t.getCPtr(com_vivox_service_vx_evt_base_t), com_vivox_service_vx_evt_base_t);
    }

    public static void destroy_message(vx_message_base_t com_vivox_service_vx_message_base_t) {
        VxClientProxyJNI.destroy_message(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
    }

    public static void destroy_req(vx_req_base_t com_vivox_service_vx_req_base_t) {
        VxClientProxyJNI.destroy_req(vx_req_base_t.getCPtr(com_vivox_service_vx_req_base_t), com_vivox_service_vx_req_base_t);
    }

    public static void destroy_resp(vx_resp_base_t com_vivox_service_vx_resp_base_t) {
        VxClientProxyJNI.destroy_resp(vx_resp_base_t.getCPtr(com_vivox_service_vx_resp_base_t), com_vivox_service_vx_resp_base_t);
    }

    public static void free_sdk_string(SWIGTYPE_p_sdk_string sWIGTYPE_p_sdk_string) {
        VxClientProxyJNI.free_sdk_string(SWIGTYPE_p_sdk_string.getCPtr(sWIGTYPE_p_sdk_string));
    }

    public static String get_java_system_property(String str) {
        return VxClientProxyJNI.get_java_system_property(str);
    }

    public static vx_message_base_t get_next_message(int i) {
        long j = VxClientProxyJNI.get_next_message(i);
        if (j == 0) {
            return null;
        }
        return new vx_message_base_t(j, false);
    }

    public static vx_message_base_t get_next_message_no_wait() {
        long j = VxClientProxyJNI.get_next_message_no_wait();
        if (j == 0) {
            return null;
        }
        return new vx_message_base_t(j, false);
    }

    public static SWIGTYPE_p_sdk_string get_stats() {
        return new SWIGTYPE_p_sdk_string(VxClientProxyJNI.get_stats(), true);
    }

    public static SWIGTYPE_p_sdk_string message_to_xml(vx_message_base_t com_vivox_service_vx_message_base_t) {
        return new SWIGTYPE_p_sdk_string(VxClientProxyJNI.message_to_xml(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t), true);
    }

    public static vx_event_type msg_evt_subtype(vx_message_base_t com_vivox_service_vx_message_base_t) {
        return vx_event_type.swigToEnum(VxClientProxyJNI.msg_evt_subtype(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t));
    }

    public static vx_request_type msg_req_subtype(vx_message_base_t com_vivox_service_vx_message_base_t) {
        return vx_request_type.swigToEnum(VxClientProxyJNI.msg_req_subtype(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t));
    }

    public static vx_response_type msg_resp_subtype(vx_message_base_t com_vivox_service_vx_message_base_t) {
        return vx_response_type.swigToEnum(VxClientProxyJNI.msg_resp_subtype(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t));
    }

    public static SWIGTYPE_p_p_vx_name_value_pair name_value_pairs_create(int i) {
        long name_value_pairs_create = VxClientProxyJNI.name_value_pairs_create(i);
        if (name_value_pairs_create == 0) {
            return null;
        }
        return new SWIGTYPE_p_p_vx_name_value_pair(name_value_pairs_create, false);
    }

    public static int register_logging_handler(String str, String str2, vx_log_level com_vivox_service_vx_log_level) {
        return VxClientProxyJNI.register_logging_handler(str, str2, com_vivox_service_vx_log_level.swigValue());
    }

    public static int register_message_notification_handler(String str, String str2) {
        return VxClientProxyJNI.register_message_notification_handler(str, str2);
    }

    public static SWIGTYPE_p_sdk_string request_to_xml(vx_req_base_t com_vivox_service_vx_req_base_t) {
        return new SWIGTYPE_p_sdk_string(VxClientProxyJNI.request_to_xml(vx_req_base_t.getCPtr(com_vivox_service_vx_req_base_t), com_vivox_service_vx_req_base_t), true);
    }

    public static String sdk_string_to_string(SWIGTYPE_p_sdk_string sWIGTYPE_p_sdk_string) {
        return VxClientProxyJNI.sdk_string_to_string(SWIGTYPE_p_sdk_string.getCPtr(sWIGTYPE_p_sdk_string));
    }

    public static void set_request_cookie(vx_req_base_t com_vivox_service_vx_req_base_t, String str) {
        VxClientProxyJNI.set_request_cookie(vx_req_base_t.getCPtr(com_vivox_service_vx_req_base_t), com_vivox_service_vx_req_base_t, str);
    }

    public static void vx_account_create(SWIGTYPE_p_p_vx_account sWIGTYPE_p_p_vx_account) {
        VxClientProxyJNI.vx_account_create(SWIGTYPE_p_p_vx_account.getCPtr(sWIGTYPE_p_p_vx_account));
    }

    public static void vx_account_free(vx_account_t com_vivox_service_vx_account_t) {
        VxClientProxyJNI.vx_account_free(vx_account_t.getCPtr(com_vivox_service_vx_account_t), com_vivox_service_vx_account_t);
    }

    public static int vx_alloc_sdk_handle(String str, int i, SWIGTYPE_p_unsigned_int sWIGTYPE_p_unsigned_int) {
        return VxClientProxyJNI.vx_alloc_sdk_handle(str, i, SWIGTYPE_p_unsigned_int.getCPtr(sWIGTYPE_p_unsigned_int));
    }

    public static int vx_apply_font_to_file(String str, String str2, String str3) {
        return VxClientProxyJNI.vx_apply_font_to_file(str, str2, str3);
    }

    public static int vx_apply_font_to_file_return_energy_ratio(String str, String str2, String str3, SWIGTYPE_p_double sWIGTYPE_p_double) {
        return VxClientProxyJNI.vx_apply_font_to_file_return_energy_ratio(str, str2, str3, SWIGTYPE_p_double.getCPtr(sWIGTYPE_p_double));
    }

    public static int vx_apply_font_to_vxz_file_return_energy_ratio(String str, String str2, String str3, SWIGTYPE_p_double sWIGTYPE_p_double) {
        return VxClientProxyJNI.vx_apply_font_to_vxz_file_return_energy_ratio(str, str2, str3, SWIGTYPE_p_double.getCPtr(sWIGTYPE_p_double));
    }

    public static void vx_auto_accept_rule_create(SWIGTYPE_p_p_vx_auto_accept_rule sWIGTYPE_p_p_vx_auto_accept_rule) {
        VxClientProxyJNI.vx_auto_accept_rule_create(SWIGTYPE_p_p_vx_auto_accept_rule.getCPtr(sWIGTYPE_p_p_vx_auto_accept_rule));
    }

    public static void vx_auto_accept_rule_free(vx_auto_accept_rule_t com_vivox_service_vx_auto_accept_rule_t) {
        VxClientProxyJNI.vx_auto_accept_rule_free(vx_auto_accept_rule_t.getCPtr(com_vivox_service_vx_auto_accept_rule_t), com_vivox_service_vx_auto_accept_rule_t);
    }

    public static void vx_auto_accept_rules_create(int i, SWIGTYPE_p_p_p_vx_auto_accept_rule sWIGTYPE_p_p_p_vx_auto_accept_rule) {
        VxClientProxyJNI.vx_auto_accept_rules_create(i, SWIGTYPE_p_p_p_vx_auto_accept_rule.getCPtr(sWIGTYPE_p_p_p_vx_auto_accept_rule));
    }

    public static void vx_auto_accept_rules_free(SWIGTYPE_p_p_vx_auto_accept_rule sWIGTYPE_p_p_vx_auto_accept_rule, int i) {
        VxClientProxyJNI.vx_auto_accept_rules_free(SWIGTYPE_p_p_vx_auto_accept_rule.getCPtr(sWIGTYPE_p_p_vx_auto_accept_rule), i);
    }

    public static void vx_block_rule_create(SWIGTYPE_p_p_vx_block_rule sWIGTYPE_p_p_vx_block_rule) {
        VxClientProxyJNI.vx_block_rule_create(SWIGTYPE_p_p_vx_block_rule.getCPtr(sWIGTYPE_p_p_vx_block_rule));
    }

    public static void vx_block_rule_free(vx_block_rule_t com_vivox_service_vx_block_rule_t) {
        VxClientProxyJNI.vx_block_rule_free(vx_block_rule_t.getCPtr(com_vivox_service_vx_block_rule_t), com_vivox_service_vx_block_rule_t);
    }

    public static void vx_block_rules_create(int i, SWIGTYPE_p_p_p_vx_block_rule sWIGTYPE_p_p_p_vx_block_rule) {
        VxClientProxyJNI.vx_block_rules_create(i, SWIGTYPE_p_p_p_vx_block_rule.getCPtr(sWIGTYPE_p_p_p_vx_block_rule));
    }

    public static void vx_block_rules_free(SWIGTYPE_p_p_vx_block_rule sWIGTYPE_p_p_vx_block_rule, int i) {
        VxClientProxyJNI.vx_block_rules_free(SWIGTYPE_p_p_vx_block_rule.getCPtr(sWIGTYPE_p_p_vx_block_rule), i);
    }

    public static void vx_buddy_create(SWIGTYPE_p_p_vx_buddy sWIGTYPE_p_p_vx_buddy) {
        VxClientProxyJNI.vx_buddy_create(SWIGTYPE_p_p_vx_buddy.getCPtr(sWIGTYPE_p_p_vx_buddy));
    }

    public static void vx_buddy_free(vx_buddy_t com_vivox_service_vx_buddy_t) {
        VxClientProxyJNI.vx_buddy_free(vx_buddy_t.getCPtr(com_vivox_service_vx_buddy_t), com_vivox_service_vx_buddy_t);
    }

    public static void vx_buddy_list_create(int i, SWIGTYPE_p_p_p_vx_buddy sWIGTYPE_p_p_p_vx_buddy) {
        VxClientProxyJNI.vx_buddy_list_create(i, SWIGTYPE_p_p_p_vx_buddy.getCPtr(sWIGTYPE_p_p_p_vx_buddy));
    }

    public static void vx_buddy_list_free(SWIGTYPE_p_p_vx_buddy sWIGTYPE_p_p_vx_buddy, int i) {
        VxClientProxyJNI.vx_buddy_list_free(SWIGTYPE_p_p_vx_buddy.getCPtr(sWIGTYPE_p_p_vx_buddy), i);
    }

    public static void vx_channel_create(SWIGTYPE_p_p_vx_channel sWIGTYPE_p_p_vx_channel) {
        VxClientProxyJNI.vx_channel_create(SWIGTYPE_p_p_vx_channel.getCPtr(sWIGTYPE_p_p_vx_channel));
    }

    public static void vx_channel_favorite_create(SWIGTYPE_p_p_vx_channel_favorite sWIGTYPE_p_p_vx_channel_favorite) {
        VxClientProxyJNI.vx_channel_favorite_create(SWIGTYPE_p_p_vx_channel_favorite.getCPtr(sWIGTYPE_p_p_vx_channel_favorite));
    }

    public static void vx_channel_favorite_free(vx_channel_favorite_t com_vivox_service_vx_channel_favorite_t) {
        VxClientProxyJNI.vx_channel_favorite_free(vx_channel_favorite_t.getCPtr(com_vivox_service_vx_channel_favorite_t), com_vivox_service_vx_channel_favorite_t);
    }

    public static void vx_channel_favorite_group_create(SWIGTYPE_p_p_vx_channel_favorite_group sWIGTYPE_p_p_vx_channel_favorite_group) {
        VxClientProxyJNI.vx_channel_favorite_group_create(SWIGTYPE_p_p_vx_channel_favorite_group.getCPtr(sWIGTYPE_p_p_vx_channel_favorite_group));
    }

    public static void vx_channel_favorite_group_free(vx_channel_favorite_group_t com_vivox_service_vx_channel_favorite_group_t) {
        VxClientProxyJNI.vx_channel_favorite_group_free(vx_channel_favorite_group_t.getCPtr(com_vivox_service_vx_channel_favorite_group_t), com_vivox_service_vx_channel_favorite_group_t);
    }

    public static void vx_channel_favorite_group_list_create(int i, SWIGTYPE_p_p_p_vx_channel_favorite_group sWIGTYPE_p_p_p_vx_channel_favorite_group) {
        VxClientProxyJNI.vx_channel_favorite_group_list_create(i, SWIGTYPE_p_p_p_vx_channel_favorite_group.getCPtr(sWIGTYPE_p_p_p_vx_channel_favorite_group));
    }

    public static void vx_channel_favorite_group_list_free(SWIGTYPE_p_p_vx_channel_favorite_group sWIGTYPE_p_p_vx_channel_favorite_group, int i) {
        VxClientProxyJNI.vx_channel_favorite_group_list_free(SWIGTYPE_p_p_vx_channel_favorite_group.getCPtr(sWIGTYPE_p_p_vx_channel_favorite_group), i);
    }

    public static void vx_channel_favorite_list_create(int i, SWIGTYPE_p_p_p_vx_channel_favorite sWIGTYPE_p_p_p_vx_channel_favorite) {
        VxClientProxyJNI.vx_channel_favorite_list_create(i, SWIGTYPE_p_p_p_vx_channel_favorite.getCPtr(sWIGTYPE_p_p_p_vx_channel_favorite));
    }

    public static void vx_channel_favorite_list_free(SWIGTYPE_p_p_vx_channel_favorite sWIGTYPE_p_p_vx_channel_favorite, int i) {
        VxClientProxyJNI.vx_channel_favorite_list_free(SWIGTYPE_p_p_vx_channel_favorite.getCPtr(sWIGTYPE_p_p_vx_channel_favorite), i);
    }

    public static void vx_channel_free(vx_channel_t com_vivox_service_vx_channel_t) {
        VxClientProxyJNI.vx_channel_free(vx_channel_t.getCPtr(com_vivox_service_vx_channel_t), com_vivox_service_vx_channel_t);
    }

    public static void vx_channel_list_create(int i, SWIGTYPE_p_p_p_vx_channel sWIGTYPE_p_p_p_vx_channel) {
        VxClientProxyJNI.vx_channel_list_create(i, SWIGTYPE_p_p_p_vx_channel.getCPtr(sWIGTYPE_p_p_p_vx_channel));
    }

    public static void vx_channel_list_free(SWIGTYPE_p_p_vx_channel sWIGTYPE_p_p_vx_channel, int i) {
        VxClientProxyJNI.vx_channel_list_free(SWIGTYPE_p_p_vx_channel.getCPtr(sWIGTYPE_p_p_vx_channel), i);
    }

    public static void vx_connectivity_test_result_create(SWIGTYPE_p_p_vx_connectivity_test_result sWIGTYPE_p_p_vx_connectivity_test_result, ND_TEST_TYPE nd_test_type) {
        VxClientProxyJNI.vx_connectivity_test_result_create(SWIGTYPE_p_p_vx_connectivity_test_result.getCPtr(sWIGTYPE_p_p_vx_connectivity_test_result), nd_test_type.swigValue());
    }

    public static void vx_connectivity_test_result_free(vx_connectivity_test_result_t com_vivox_service_vx_connectivity_test_result_t) {
        VxClientProxyJNI.vx_connectivity_test_result_free(vx_connectivity_test_result_t.getCPtr(com_vivox_service_vx_connectivity_test_result_t), com_vivox_service_vx_connectivity_test_result_t);
    }

    public static void vx_connectivity_test_results_create(int i, SWIGTYPE_p_p_p_vx_connectivity_test_result sWIGTYPE_p_p_p_vx_connectivity_test_result) {
        VxClientProxyJNI.vx_connectivity_test_results_create(i, SWIGTYPE_p_p_p_vx_connectivity_test_result.getCPtr(sWIGTYPE_p_p_p_vx_connectivity_test_result));
    }

    public static void vx_connectivity_test_results_free(SWIGTYPE_p_p_vx_connectivity_test_result sWIGTYPE_p_p_vx_connectivity_test_result, int i) {
        VxClientProxyJNI.vx_connectivity_test_results_free(SWIGTYPE_p_p_vx_connectivity_test_result.getCPtr(sWIGTYPE_p_p_vx_connectivity_test_result), i);
    }

    public static void vx_cookie_create(String str, SWIGTYPE_p_p_char sWIGTYPE_p_p_char) {
        VxClientProxyJNI.vx_cookie_create(str, SWIGTYPE_p_p_char.getCPtr(sWIGTYPE_p_p_char));
    }

    public static void vx_cookie_free(SWIGTYPE_p_p_char sWIGTYPE_p_p_char) {
        VxClientProxyJNI.vx_cookie_free(SWIGTYPE_p_p_char.getCPtr(sWIGTYPE_p_p_char));
    }

    public static SWIGTYPE_p_void vx_copy_audioBuffer(SWIGTYPE_p_void sWIGTYPE_p_void) {
        long vx_copy_audioBuffer = VxClientProxyJNI.vx_copy_audioBuffer(SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void));
        if (vx_copy_audioBuffer == 0) {
            return null;
        }
        return new SWIGTYPE_p_void(vx_copy_audioBuffer, false);
    }

    public static int vx_create_account(String str, String str2, String str3, String str4, String str5) {
        return VxClientProxyJNI.vx_create_account(str, str2, str3, str4, str5);
    }

    public static int vx_delete_crash_dump(int i) {
        return VxClientProxyJNI.vx_delete_crash_dump(i);
    }

    public static void vx_device_create(SWIGTYPE_p_p_vx_device sWIGTYPE_p_p_vx_device) {
        VxClientProxyJNI.vx_device_create(SWIGTYPE_p_p_vx_device.getCPtr(sWIGTYPE_p_p_vx_device));
    }

    public static void vx_device_free(vx_device_t com_vivox_service_vx_device_t) {
        VxClientProxyJNI.vx_device_free(vx_device_t.getCPtr(com_vivox_service_vx_device_t), com_vivox_service_vx_device_t);
    }

    public static void vx_devices_create(int i, SWIGTYPE_p_p_p_vx_device sWIGTYPE_p_p_p_vx_device) {
        VxClientProxyJNI.vx_devices_create(i, SWIGTYPE_p_p_p_vx_device.getCPtr(sWIGTYPE_p_p_p_vx_device));
    }

    public static void vx_devices_free(SWIGTYPE_p_p_vx_device sWIGTYPE_p_p_vx_device, int i) {
        VxClientProxyJNI.vx_devices_free(SWIGTYPE_p_p_vx_device.getCPtr(sWIGTYPE_p_p_vx_device), i);
    }

    public static void vx_event_to_xml(SWIGTYPE_p_void sWIGTYPE_p_void, SWIGTYPE_p_p_char sWIGTYPE_p_p_char) {
        VxClientProxyJNI.vx_event_to_xml(SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void), SWIGTYPE_p_p_char.getCPtr(sWIGTYPE_p_p_char));
    }

    public static vx_buddy_t vx_evt_buddy_and_group_list_changed_t_get_buddies_item(vx_evt_buddy_and_group_list_changed_t com_vivox_service_vx_evt_buddy_and_group_list_changed_t, int i) {
        long vx_evt_buddy_and_group_list_changed_t_get_buddies_item = VxClientProxyJNI.vx_evt_buddy_and_group_list_changed_t_get_buddies_item(vx_evt_buddy_and_group_list_changed_t.getCPtr(com_vivox_service_vx_evt_buddy_and_group_list_changed_t), com_vivox_service_vx_evt_buddy_and_group_list_changed_t, i);
        if (vx_evt_buddy_and_group_list_changed_t_get_buddies_item == 0) {
            return null;
        }
        return new vx_buddy_t(vx_evt_buddy_and_group_list_changed_t_get_buddies_item, false);
    }

    public static vx_group_t vx_evt_buddy_and_group_list_changed_t_get_groups_item(vx_evt_buddy_and_group_list_changed_t com_vivox_service_vx_evt_buddy_and_group_list_changed_t, int i) {
        long vx_evt_buddy_and_group_list_changed_t_get_groups_item = VxClientProxyJNI.vx_evt_buddy_and_group_list_changed_t_get_groups_item(vx_evt_buddy_and_group_list_changed_t.getCPtr(com_vivox_service_vx_evt_buddy_and_group_list_changed_t), com_vivox_service_vx_evt_buddy_and_group_list_changed_t, i);
        if (vx_evt_buddy_and_group_list_changed_t_get_groups_item == 0) {
            return null;
        }
        return new vx_group_t(vx_evt_buddy_and_group_list_changed_t_get_groups_item, false);
    }

    public static vx_participant_diagnostic_state_t vx_evt_participant_updated_t_get_diagnostic_states_item(vx_evt_participant_updated_t com_vivox_service_vx_evt_participant_updated_t, int i) {
        return vx_participant_diagnostic_state_t.swigToEnum(VxClientProxyJNI.vx_evt_participant_updated_t_get_diagnostic_states_item(vx_evt_participant_updated_t.getCPtr(com_vivox_service_vx_evt_participant_updated_t), com_vivox_service_vx_evt_participant_updated_t, i));
    }

    public static double vx_evt_session_updated_t_get_speaker_position_item(vx_evt_session_updated_t com_vivox_service_vx_evt_session_updated_t, int i) {
        return VxClientProxyJNI.vx_evt_session_updated_t_get_speaker_position_item(vx_evt_session_updated_t.getCPtr(com_vivox_service_vx_evt_session_updated_t), com_vivox_service_vx_evt_session_updated_t, i);
    }

    public static int vx_export_audioBuffer_to_wav_file(SWIGTYPE_p_void sWIGTYPE_p_void, String str) {
        return VxClientProxyJNI.vx_export_audioBuffer_to_wav_file(SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void), str);
    }

    public static int vx_export_vxr_expanded(String str, String str2, SWIGTYPE_p_f_p_void_int_int__void sWIGTYPE_p_f_p_void_int_int__void, SWIGTYPE_p_void sWIGTYPE_p_void) {
        return VxClientProxyJNI.vx_export_vxr_expanded(str, str2, SWIGTYPE_p_f_p_void_int_int__void.getCPtr(sWIGTYPE_p_f_p_void_int_int__void), SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void));
    }

    public static int vx_export_vxr_mixed(String str, String str2, SWIGTYPE_p_f_p_void_int_int__void sWIGTYPE_p_f_p_void_int_int__void, SWIGTYPE_p_void sWIGTYPE_p_void) {
        return VxClientProxyJNI.vx_export_vxr_mixed(str, str2, SWIGTYPE_p_f_p_void_int_int__void.getCPtr(sWIGTYPE_p_f_p_void_int_int__void), SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void));
    }

    public static void vx_free(String str) {
        VxClientProxyJNI.vx_free(str);
    }

    public static void vx_free_audioBuffer(SWIGTYPE_p_p_void sWIGTYPE_p_p_void) {
        VxClientProxyJNI.vx_free_audioBuffer(SWIGTYPE_p_p_void.getCPtr(sWIGTYPE_p_p_void));
    }

    public static int vx_free_sdk_handle(long j) {
        return VxClientProxyJNI.vx_free_sdk_handle(j);
    }

    public static double vx_get_audioBuffer_duration(SWIGTYPE_p_void sWIGTYPE_p_void) {
        return VxClientProxyJNI.vx_get_audioBuffer_duration(SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void));
    }

    public static int vx_get_crash_dump_count() {
        return VxClientProxyJNI.vx_get_crash_dump_count();
    }

    public static int vx_get_crash_dump_generation() {
        return VxClientProxyJNI.vx_get_crash_dump_generation();
    }

    public static SWIGTYPE_p_time_t vx_get_crash_dump_timestamp(int i) {
        return new SWIGTYPE_p_time_t(VxClientProxyJNI.vx_get_crash_dump_timestamp(i), true);
    }

    public static int vx_get_default_config(vx_sdk_config_t com_vivox_service_vx_sdk_config_t) {
        return VxClientProxyJNI.vx_get_default_config(vx_sdk_config_t.getCPtr(com_vivox_service_vx_sdk_config_t), com_vivox_service_vx_sdk_config_t);
    }

    public static String vx_get_error_string(int i) {
        return VxClientProxyJNI.vx_get_error_string(i);
    }

    public static int vx_get_message(SWIGTYPE_p_p_vx_message_base sWIGTYPE_p_p_vx_message_base) {
        return VxClientProxyJNI.vx_get_message(SWIGTYPE_p_p_vx_message_base.getCPtr(sWIGTYPE_p_p_vx_message_base));
    }

    public static vx_message_type vx_get_message_type(String str) {
        return vx_message_type.swigToEnum(VxClientProxyJNI.vx_get_message_type(str));
    }

    public static int vx_get_preferred_codec(SWIGTYPE_p_int sWIGTYPE_p_int) {
        return VxClientProxyJNI.vx_get_preferred_codec(SWIGTYPE_p_int.getCPtr(sWIGTYPE_p_int));
    }

    public static String vx_get_sdk_version_info() {
        return VxClientProxyJNI.vx_get_sdk_version_info();
    }

    public static int vx_get_system_stats(vx_system_stats_t com_vivox_service_vx_system_stats_t) {
        return VxClientProxyJNI.vx_get_system_stats(vx_system_stats_t.getCPtr(com_vivox_service_vx_system_stats_t), com_vivox_service_vx_system_stats_t);
    }

    public static BigInteger vx_get_time_ms() {
        return VxClientProxyJNI.vx_get_time_ms();
    }

    public static void vx_group_create(SWIGTYPE_p_p_vx_group sWIGTYPE_p_p_vx_group) {
        VxClientProxyJNI.vx_group_create(SWIGTYPE_p_p_vx_group.getCPtr(sWIGTYPE_p_p_vx_group));
    }

    public static void vx_group_free(vx_group_t com_vivox_service_vx_group_t) {
        VxClientProxyJNI.vx_group_free(vx_group_t.getCPtr(com_vivox_service_vx_group_t), com_vivox_service_vx_group_t);
    }

    public static void vx_group_list_create(int i, SWIGTYPE_p_p_p_vx_group sWIGTYPE_p_p_p_vx_group) {
        VxClientProxyJNI.vx_group_list_create(i, SWIGTYPE_p_p_p_vx_group.getCPtr(sWIGTYPE_p_p_p_vx_group));
    }

    public static void vx_group_list_free(SWIGTYPE_p_p_vx_group sWIGTYPE_p_p_vx_group, int i) {
        VxClientProxyJNI.vx_group_list_free(SWIGTYPE_p_p_vx_group.getCPtr(sWIGTYPE_p_p_vx_group), i);
    }

    public static int vx_initialize() {
        return VxClientProxyJNI.vx_initialize();
    }

    public static int vx_initialize2(vx_sdk_config_t com_vivox_service_vx_sdk_config_t) {
        return VxClientProxyJNI.vx_initialize2(vx_sdk_config_t.getCPtr(com_vivox_service_vx_sdk_config_t), com_vivox_service_vx_sdk_config_t);
    }

    public static int vx_issue_request(vx_req_base_t com_vivox_service_vx_req_base_t) {
        return VxClientProxyJNI.vx_issue_request(vx_req_base_t.getCPtr(com_vivox_service_vx_req_base_t), com_vivox_service_vx_req_base_t);
    }

    public static vx_evt_account_login_state_change_t vx_message_base_t2vx_evt_account_login_state_change_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_account_login_state_change_t = VxClientProxyJNI.vx_message_base_t2vx_evt_account_login_state_change_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_account_login_state_change_t == 0) {
            return null;
        }
        return new vx_evt_account_login_state_change_t(vx_message_base_t2vx_evt_account_login_state_change_t, false);
    }

    public static vx_evt_aux_audio_properties_t vx_message_base_t2vx_evt_aux_audio_properties_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_aux_audio_properties_t = VxClientProxyJNI.vx_message_base_t2vx_evt_aux_audio_properties_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_aux_audio_properties_t == 0) {
            return null;
        }
        return new vx_evt_aux_audio_properties_t(vx_message_base_t2vx_evt_aux_audio_properties_t, false);
    }

    public static vx_evt_buddy_and_group_list_changed_t vx_message_base_t2vx_evt_buddy_and_group_list_changed_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_buddy_and_group_list_changed_t = VxClientProxyJNI.vx_message_base_t2vx_evt_buddy_and_group_list_changed_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_buddy_and_group_list_changed_t == 0) {
            return null;
        }
        return new vx_evt_buddy_and_group_list_changed_t(vx_message_base_t2vx_evt_buddy_and_group_list_changed_t, false);
    }

    public static vx_evt_buddy_changed_t vx_message_base_t2vx_evt_buddy_changed_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_buddy_changed_t = VxClientProxyJNI.vx_message_base_t2vx_evt_buddy_changed_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_buddy_changed_t == 0) {
            return null;
        }
        return new vx_evt_buddy_changed_t(vx_message_base_t2vx_evt_buddy_changed_t, false);
    }

    public static vx_evt_buddy_group_changed_t vx_message_base_t2vx_evt_buddy_group_changed_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_buddy_group_changed_t = VxClientProxyJNI.vx_message_base_t2vx_evt_buddy_group_changed_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_buddy_group_changed_t == 0) {
            return null;
        }
        return new vx_evt_buddy_group_changed_t(vx_message_base_t2vx_evt_buddy_group_changed_t, false);
    }

    public static vx_evt_buddy_presence_t vx_message_base_t2vx_evt_buddy_presence_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_buddy_presence_t = VxClientProxyJNI.vx_message_base_t2vx_evt_buddy_presence_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_buddy_presence_t == 0) {
            return null;
        }
        return new vx_evt_buddy_presence_t(vx_message_base_t2vx_evt_buddy_presence_t, false);
    }

    public static vx_evt_idle_state_changed_t vx_message_base_t2vx_evt_idle_state_changed_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_idle_state_changed_t = VxClientProxyJNI.vx_message_base_t2vx_evt_idle_state_changed_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_idle_state_changed_t == 0) {
            return null;
        }
        return new vx_evt_idle_state_changed_t(vx_message_base_t2vx_evt_idle_state_changed_t, false);
    }

    public static vx_evt_keyboard_mouse_t vx_message_base_t2vx_evt_keyboard_mouse_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_keyboard_mouse_t = VxClientProxyJNI.vx_message_base_t2vx_evt_keyboard_mouse_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_keyboard_mouse_t == 0) {
            return null;
        }
        return new vx_evt_keyboard_mouse_t(vx_message_base_t2vx_evt_keyboard_mouse_t, false);
    }

    public static vx_evt_media_completion_t vx_message_base_t2vx_evt_media_completion_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_media_completion_t = VxClientProxyJNI.vx_message_base_t2vx_evt_media_completion_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_media_completion_t == 0) {
            return null;
        }
        return new vx_evt_media_completion_t(vx_message_base_t2vx_evt_media_completion_t, false);
    }

    public static vx_evt_media_stream_updated_t vx_message_base_t2vx_evt_media_stream_updated_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_media_stream_updated_t = VxClientProxyJNI.vx_message_base_t2vx_evt_media_stream_updated_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_media_stream_updated_t == 0) {
            return null;
        }
        return new vx_evt_media_stream_updated_t(vx_message_base_t2vx_evt_media_stream_updated_t, false);
    }

    public static vx_evt_message_t vx_message_base_t2vx_evt_message_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_message_t = VxClientProxyJNI.vx_message_base_t2vx_evt_message_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_message_t == 0) {
            return null;
        }
        return new vx_evt_message_t(vx_message_base_t2vx_evt_message_t, false);
    }

    public static vx_evt_network_message_t vx_message_base_t2vx_evt_network_message_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_network_message_t = VxClientProxyJNI.vx_message_base_t2vx_evt_network_message_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_network_message_t == 0) {
            return null;
        }
        return new vx_evt_network_message_t(vx_message_base_t2vx_evt_network_message_t, false);
    }

    public static vx_evt_participant_added_t vx_message_base_t2vx_evt_participant_added_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_participant_added_t = VxClientProxyJNI.vx_message_base_t2vx_evt_participant_added_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_participant_added_t == 0) {
            return null;
        }
        return new vx_evt_participant_added_t(vx_message_base_t2vx_evt_participant_added_t, false);
    }

    public static vx_evt_participant_removed_t vx_message_base_t2vx_evt_participant_removed_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_participant_removed_t = VxClientProxyJNI.vx_message_base_t2vx_evt_participant_removed_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_participant_removed_t == 0) {
            return null;
        }
        return new vx_evt_participant_removed_t(vx_message_base_t2vx_evt_participant_removed_t, false);
    }

    public static vx_evt_participant_updated_t vx_message_base_t2vx_evt_participant_updated_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_participant_updated_t = VxClientProxyJNI.vx_message_base_t2vx_evt_participant_updated_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_participant_updated_t == 0) {
            return null;
        }
        return new vx_evt_participant_updated_t(vx_message_base_t2vx_evt_participant_updated_t, false);
    }

    public static vx_evt_server_app_data_t vx_message_base_t2vx_evt_server_app_data_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_server_app_data_t = VxClientProxyJNI.vx_message_base_t2vx_evt_server_app_data_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_server_app_data_t == 0) {
            return null;
        }
        return new vx_evt_server_app_data_t(vx_message_base_t2vx_evt_server_app_data_t, false);
    }

    public static vx_evt_session_added_t vx_message_base_t2vx_evt_session_added_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_session_added_t = VxClientProxyJNI.vx_message_base_t2vx_evt_session_added_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_session_added_t == 0) {
            return null;
        }
        return new vx_evt_session_added_t(vx_message_base_t2vx_evt_session_added_t, false);
    }

    public static vx_evt_session_notification_t vx_message_base_t2vx_evt_session_notification_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_session_notification_t = VxClientProxyJNI.vx_message_base_t2vx_evt_session_notification_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_session_notification_t == 0) {
            return null;
        }
        return new vx_evt_session_notification_t(vx_message_base_t2vx_evt_session_notification_t, false);
    }

    public static vx_evt_session_removed_t vx_message_base_t2vx_evt_session_removed_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_session_removed_t = VxClientProxyJNI.vx_message_base_t2vx_evt_session_removed_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_session_removed_t == 0) {
            return null;
        }
        return new vx_evt_session_removed_t(vx_message_base_t2vx_evt_session_removed_t, false);
    }

    public static vx_evt_session_updated_t vx_message_base_t2vx_evt_session_updated_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_session_updated_t = VxClientProxyJNI.vx_message_base_t2vx_evt_session_updated_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_session_updated_t == 0) {
            return null;
        }
        return new vx_evt_session_updated_t(vx_message_base_t2vx_evt_session_updated_t, false);
    }

    public static vx_evt_sessiongroup_added_t vx_message_base_t2vx_evt_sessiongroup_added_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_sessiongroup_added_t = VxClientProxyJNI.vx_message_base_t2vx_evt_sessiongroup_added_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_sessiongroup_added_t == 0) {
            return null;
        }
        return new vx_evt_sessiongroup_added_t(vx_message_base_t2vx_evt_sessiongroup_added_t, false);
    }

    public static vx_evt_sessiongroup_playback_frame_played_t vx_message_base_t2vx_evt_sessiongroup_playback_frame_played_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_sessiongroup_playback_frame_played_t = VxClientProxyJNI.vx_message_base_t2vx_evt_sessiongroup_playback_frame_played_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_sessiongroup_playback_frame_played_t == 0) {
            return null;
        }
        return new vx_evt_sessiongroup_playback_frame_played_t(vx_message_base_t2vx_evt_sessiongroup_playback_frame_played_t, false);
    }

    public static vx_evt_sessiongroup_removed_t vx_message_base_t2vx_evt_sessiongroup_removed_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_sessiongroup_removed_t = VxClientProxyJNI.vx_message_base_t2vx_evt_sessiongroup_removed_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_sessiongroup_removed_t == 0) {
            return null;
        }
        return new vx_evt_sessiongroup_removed_t(vx_message_base_t2vx_evt_sessiongroup_removed_t, false);
    }

    public static vx_evt_sessiongroup_updated_t vx_message_base_t2vx_evt_sessiongroup_updated_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_sessiongroup_updated_t = VxClientProxyJNI.vx_message_base_t2vx_evt_sessiongroup_updated_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_sessiongroup_updated_t == 0) {
            return null;
        }
        return new vx_evt_sessiongroup_updated_t(vx_message_base_t2vx_evt_sessiongroup_updated_t, false);
    }

    public static vx_evt_subscription_t vx_message_base_t2vx_evt_subscription_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_subscription_t = VxClientProxyJNI.vx_message_base_t2vx_evt_subscription_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_subscription_t == 0) {
            return null;
        }
        return new vx_evt_subscription_t(vx_message_base_t2vx_evt_subscription_t, false);
    }

    public static vx_evt_text_stream_updated_t vx_message_base_t2vx_evt_text_stream_updated_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_text_stream_updated_t = VxClientProxyJNI.vx_message_base_t2vx_evt_text_stream_updated_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_text_stream_updated_t == 0) {
            return null;
        }
        return new vx_evt_text_stream_updated_t(vx_message_base_t2vx_evt_text_stream_updated_t, false);
    }

    public static vx_evt_user_app_data_t vx_message_base_t2vx_evt_user_app_data_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_user_app_data_t = VxClientProxyJNI.vx_message_base_t2vx_evt_user_app_data_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_user_app_data_t == 0) {
            return null;
        }
        return new vx_evt_user_app_data_t(vx_message_base_t2vx_evt_user_app_data_t, false);
    }

    public static vx_evt_voice_service_connection_state_changed_t vx_message_base_t2vx_evt_voice_service_connection_state_changed_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_evt_voice_service_connection_state_changed_t = VxClientProxyJNI.vx_message_base_t2vx_evt_voice_service_connection_state_changed_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_evt_voice_service_connection_state_changed_t == 0) {
            return null;
        }
        return new vx_evt_voice_service_connection_state_changed_t(vx_message_base_t2vx_evt_voice_service_connection_state_changed_t, false);
    }

    public static vx_req_account_anonymous_login_t vx_message_base_t2vx_req_account_anonymous_login_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_anonymous_login_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_anonymous_login_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_anonymous_login_t == 0) {
            return null;
        }
        return new vx_req_account_anonymous_login_t(vx_message_base_t2vx_req_account_anonymous_login_t, false);
    }

    public static vx_req_account_authtoken_login_t vx_message_base_t2vx_req_account_authtoken_login_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_authtoken_login_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_authtoken_login_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_authtoken_login_t == 0) {
            return null;
        }
        return new vx_req_account_authtoken_login_t(vx_message_base_t2vx_req_account_authtoken_login_t, false);
    }

    public static vx_req_account_buddy_delete_t vx_message_base_t2vx_req_account_buddy_delete_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_buddy_delete_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_buddy_delete_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_buddy_delete_t == 0) {
            return null;
        }
        return new vx_req_account_buddy_delete_t(vx_message_base_t2vx_req_account_buddy_delete_t, false);
    }

    public static vx_req_account_buddy_search_t vx_message_base_t2vx_req_account_buddy_search_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_buddy_search_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_buddy_search_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_buddy_search_t == 0) {
            return null;
        }
        return new vx_req_account_buddy_search_t(vx_message_base_t2vx_req_account_buddy_search_t, false);
    }

    public static vx_req_account_buddy_set_t vx_message_base_t2vx_req_account_buddy_set_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_buddy_set_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_buddy_set_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_buddy_set_t == 0) {
            return null;
        }
        return new vx_req_account_buddy_set_t(vx_message_base_t2vx_req_account_buddy_set_t, false);
    }

    public static vx_req_account_buddygroup_delete_t vx_message_base_t2vx_req_account_buddygroup_delete_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_buddygroup_delete_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_buddygroup_delete_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_buddygroup_delete_t == 0) {
            return null;
        }
        return new vx_req_account_buddygroup_delete_t(vx_message_base_t2vx_req_account_buddygroup_delete_t, false);
    }

    public static vx_req_account_buddygroup_set_t vx_message_base_t2vx_req_account_buddygroup_set_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_buddygroup_set_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_buddygroup_set_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_buddygroup_set_t == 0) {
            return null;
        }
        return new vx_req_account_buddygroup_set_t(vx_message_base_t2vx_req_account_buddygroup_set_t, false);
    }

    public static vx_req_account_channel_add_acl_t vx_message_base_t2vx_req_account_channel_add_acl_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_channel_add_acl_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_channel_add_acl_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_channel_add_acl_t == 0) {
            return null;
        }
        return new vx_req_account_channel_add_acl_t(vx_message_base_t2vx_req_account_channel_add_acl_t, false);
    }

    public static vx_req_account_channel_add_moderator_t vx_message_base_t2vx_req_account_channel_add_moderator_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_channel_add_moderator_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_channel_add_moderator_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_channel_add_moderator_t == 0) {
            return null;
        }
        return new vx_req_account_channel_add_moderator_t(vx_message_base_t2vx_req_account_channel_add_moderator_t, false);
    }

    public static vx_req_account_channel_change_owner_t vx_message_base_t2vx_req_account_channel_change_owner_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_channel_change_owner_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_channel_change_owner_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_channel_change_owner_t == 0) {
            return null;
        }
        return new vx_req_account_channel_change_owner_t(vx_message_base_t2vx_req_account_channel_change_owner_t, false);
    }

    public static vx_req_account_channel_create_t vx_message_base_t2vx_req_account_channel_create_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_channel_create_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_channel_create_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_channel_create_t == 0) {
            return null;
        }
        return new vx_req_account_channel_create_t(vx_message_base_t2vx_req_account_channel_create_t, false);
    }

    public static vx_req_account_channel_delete_t vx_message_base_t2vx_req_account_channel_delete_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_channel_delete_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_channel_delete_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_channel_delete_t == 0) {
            return null;
        }
        return new vx_req_account_channel_delete_t(vx_message_base_t2vx_req_account_channel_delete_t, false);
    }

    public static vx_req_account_channel_favorite_delete_t vx_message_base_t2vx_req_account_channel_favorite_delete_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_channel_favorite_delete_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_channel_favorite_delete_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_channel_favorite_delete_t == 0) {
            return null;
        }
        return new vx_req_account_channel_favorite_delete_t(vx_message_base_t2vx_req_account_channel_favorite_delete_t, false);
    }

    public static vx_req_account_channel_favorite_group_delete_t vx_message_base_t2vx_req_account_channel_favorite_group_delete_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_channel_favorite_group_delete_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_channel_favorite_group_delete_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_channel_favorite_group_delete_t == 0) {
            return null;
        }
        return new vx_req_account_channel_favorite_group_delete_t(vx_message_base_t2vx_req_account_channel_favorite_group_delete_t, false);
    }

    public static vx_req_account_channel_favorite_group_set_t vx_message_base_t2vx_req_account_channel_favorite_group_set_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_channel_favorite_group_set_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_channel_favorite_group_set_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_channel_favorite_group_set_t == 0) {
            return null;
        }
        return new vx_req_account_channel_favorite_group_set_t(vx_message_base_t2vx_req_account_channel_favorite_group_set_t, false);
    }

    public static vx_req_account_channel_favorite_set_t vx_message_base_t2vx_req_account_channel_favorite_set_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_channel_favorite_set_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_channel_favorite_set_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_channel_favorite_set_t == 0) {
            return null;
        }
        return new vx_req_account_channel_favorite_set_t(vx_message_base_t2vx_req_account_channel_favorite_set_t, false);
    }

    public static vx_req_account_channel_favorites_get_list_t vx_message_base_t2vx_req_account_channel_favorites_get_list_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_channel_favorites_get_list_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_channel_favorites_get_list_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_channel_favorites_get_list_t == 0) {
            return null;
        }
        return new vx_req_account_channel_favorites_get_list_t(vx_message_base_t2vx_req_account_channel_favorites_get_list_t, false);
    }

    public static vx_req_account_channel_get_acl_t vx_message_base_t2vx_req_account_channel_get_acl_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_channel_get_acl_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_channel_get_acl_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_channel_get_acl_t == 0) {
            return null;
        }
        return new vx_req_account_channel_get_acl_t(vx_message_base_t2vx_req_account_channel_get_acl_t, false);
    }

    public static vx_req_account_channel_get_info_t vx_message_base_t2vx_req_account_channel_get_info_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_channel_get_info_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_channel_get_info_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_channel_get_info_t == 0) {
            return null;
        }
        return new vx_req_account_channel_get_info_t(vx_message_base_t2vx_req_account_channel_get_info_t, false);
    }

    public static vx_req_account_channel_get_moderators_t vx_message_base_t2vx_req_account_channel_get_moderators_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_channel_get_moderators_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_channel_get_moderators_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_channel_get_moderators_t == 0) {
            return null;
        }
        return new vx_req_account_channel_get_moderators_t(vx_message_base_t2vx_req_account_channel_get_moderators_t, false);
    }

    public static vx_req_account_channel_get_participants_t vx_message_base_t2vx_req_account_channel_get_participants_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_channel_get_participants_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_channel_get_participants_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_channel_get_participants_t == 0) {
            return null;
        }
        return new vx_req_account_channel_get_participants_t(vx_message_base_t2vx_req_account_channel_get_participants_t, false);
    }

    public static vx_req_account_channel_remove_acl_t vx_message_base_t2vx_req_account_channel_remove_acl_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_channel_remove_acl_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_channel_remove_acl_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_channel_remove_acl_t == 0) {
            return null;
        }
        return new vx_req_account_channel_remove_acl_t(vx_message_base_t2vx_req_account_channel_remove_acl_t, false);
    }

    public static vx_req_account_channel_remove_moderator_t vx_message_base_t2vx_req_account_channel_remove_moderator_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_channel_remove_moderator_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_channel_remove_moderator_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_channel_remove_moderator_t == 0) {
            return null;
        }
        return new vx_req_account_channel_remove_moderator_t(vx_message_base_t2vx_req_account_channel_remove_moderator_t, false);
    }

    public static vx_req_account_channel_search_t vx_message_base_t2vx_req_account_channel_search_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_channel_search_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_channel_search_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_channel_search_t == 0) {
            return null;
        }
        return new vx_req_account_channel_search_t(vx_message_base_t2vx_req_account_channel_search_t, false);
    }

    public static vx_req_account_channel_update_t vx_message_base_t2vx_req_account_channel_update_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_channel_update_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_channel_update_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_channel_update_t == 0) {
            return null;
        }
        return new vx_req_account_channel_update_t(vx_message_base_t2vx_req_account_channel_update_t, false);
    }

    public static vx_req_account_create_auto_accept_rule_t vx_message_base_t2vx_req_account_create_auto_accept_rule_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_create_auto_accept_rule_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_create_auto_accept_rule_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_create_auto_accept_rule_t == 0) {
            return null;
        }
        return new vx_req_account_create_auto_accept_rule_t(vx_message_base_t2vx_req_account_create_auto_accept_rule_t, false);
    }

    public static vx_req_account_create_block_rule_t vx_message_base_t2vx_req_account_create_block_rule_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_create_block_rule_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_create_block_rule_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_create_block_rule_t == 0) {
            return null;
        }
        return new vx_req_account_create_block_rule_t(vx_message_base_t2vx_req_account_create_block_rule_t, false);
    }

    public static vx_req_account_delete_auto_accept_rule_t vx_message_base_t2vx_req_account_delete_auto_accept_rule_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_delete_auto_accept_rule_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_delete_auto_accept_rule_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_delete_auto_accept_rule_t == 0) {
            return null;
        }
        return new vx_req_account_delete_auto_accept_rule_t(vx_message_base_t2vx_req_account_delete_auto_accept_rule_t, false);
    }

    public static vx_req_account_delete_block_rule_t vx_message_base_t2vx_req_account_delete_block_rule_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_delete_block_rule_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_delete_block_rule_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_delete_block_rule_t == 0) {
            return null;
        }
        return new vx_req_account_delete_block_rule_t(vx_message_base_t2vx_req_account_delete_block_rule_t, false);
    }

    public static vx_req_account_get_account_t vx_message_base_t2vx_req_account_get_account_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_get_account_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_get_account_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_get_account_t == 0) {
            return null;
        }
        return new vx_req_account_get_account_t(vx_message_base_t2vx_req_account_get_account_t, false);
    }

    public static vx_req_account_get_session_fonts_t vx_message_base_t2vx_req_account_get_session_fonts_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_get_session_fonts_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_get_session_fonts_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_get_session_fonts_t == 0) {
            return null;
        }
        return new vx_req_account_get_session_fonts_t(vx_message_base_t2vx_req_account_get_session_fonts_t, false);
    }

    public static vx_req_account_get_template_fonts_t vx_message_base_t2vx_req_account_get_template_fonts_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_get_template_fonts_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_get_template_fonts_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_get_template_fonts_t == 0) {
            return null;
        }
        return new vx_req_account_get_template_fonts_t(vx_message_base_t2vx_req_account_get_template_fonts_t, false);
    }

    public static vx_req_account_list_auto_accept_rules_t vx_message_base_t2vx_req_account_list_auto_accept_rules_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_list_auto_accept_rules_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_list_auto_accept_rules_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_list_auto_accept_rules_t == 0) {
            return null;
        }
        return new vx_req_account_list_auto_accept_rules_t(vx_message_base_t2vx_req_account_list_auto_accept_rules_t, false);
    }

    public static vx_req_account_list_block_rules_t vx_message_base_t2vx_req_account_list_block_rules_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_list_block_rules_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_list_block_rules_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_list_block_rules_t == 0) {
            return null;
        }
        return new vx_req_account_list_block_rules_t(vx_message_base_t2vx_req_account_list_block_rules_t, false);
    }

    public static vx_req_account_list_buddies_and_groups_t vx_message_base_t2vx_req_account_list_buddies_and_groups_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_list_buddies_and_groups_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_list_buddies_and_groups_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_list_buddies_and_groups_t == 0) {
            return null;
        }
        return new vx_req_account_list_buddies_and_groups_t(vx_message_base_t2vx_req_account_list_buddies_and_groups_t, false);
    }

    public static vx_req_account_login_t vx_message_base_t2vx_req_account_login_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_login_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_login_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_login_t == 0) {
            return null;
        }
        return new vx_req_account_login_t(vx_message_base_t2vx_req_account_login_t, false);
    }

    public static vx_req_account_logout_t vx_message_base_t2vx_req_account_logout_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_logout_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_logout_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_logout_t == 0) {
            return null;
        }
        return new vx_req_account_logout_t(vx_message_base_t2vx_req_account_logout_t, false);
    }

    public static vx_req_account_post_crash_dump_t vx_message_base_t2vx_req_account_post_crash_dump_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_post_crash_dump_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_post_crash_dump_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_post_crash_dump_t == 0) {
            return null;
        }
        return new vx_req_account_post_crash_dump_t(vx_message_base_t2vx_req_account_post_crash_dump_t, false);
    }

    public static vx_req_account_send_message_t vx_message_base_t2vx_req_account_send_message_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_send_message_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_send_message_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_send_message_t == 0) {
            return null;
        }
        return new vx_req_account_send_message_t(vx_message_base_t2vx_req_account_send_message_t, false);
    }

    public static vx_req_account_send_sms_t vx_message_base_t2vx_req_account_send_sms_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_send_sms_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_send_sms_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_send_sms_t == 0) {
            return null;
        }
        return new vx_req_account_send_sms_t(vx_message_base_t2vx_req_account_send_sms_t, false);
    }

    public static vx_req_account_send_subscription_reply_t vx_message_base_t2vx_req_account_send_subscription_reply_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_send_subscription_reply_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_send_subscription_reply_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_send_subscription_reply_t == 0) {
            return null;
        }
        return new vx_req_account_send_subscription_reply_t(vx_message_base_t2vx_req_account_send_subscription_reply_t, false);
    }

    public static vx_req_account_send_user_app_data_t vx_message_base_t2vx_req_account_send_user_app_data_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_send_user_app_data_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_send_user_app_data_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_send_user_app_data_t == 0) {
            return null;
        }
        return new vx_req_account_send_user_app_data_t(vx_message_base_t2vx_req_account_send_user_app_data_t, false);
    }

    public static vx_req_account_set_login_properties_t vx_message_base_t2vx_req_account_set_login_properties_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_set_login_properties_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_set_login_properties_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_set_login_properties_t == 0) {
            return null;
        }
        return new vx_req_account_set_login_properties_t(vx_message_base_t2vx_req_account_set_login_properties_t, false);
    }

    public static vx_req_account_set_presence_t vx_message_base_t2vx_req_account_set_presence_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_set_presence_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_set_presence_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_set_presence_t == 0) {
            return null;
        }
        return new vx_req_account_set_presence_t(vx_message_base_t2vx_req_account_set_presence_t, false);
    }

    public static vx_req_account_update_account_t vx_message_base_t2vx_req_account_update_account_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_update_account_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_update_account_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_update_account_t == 0) {
            return null;
        }
        return new vx_req_account_update_account_t(vx_message_base_t2vx_req_account_update_account_t, false);
    }

    public static vx_req_account_web_call_t vx_message_base_t2vx_req_account_web_call_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_account_web_call_t = VxClientProxyJNI.vx_message_base_t2vx_req_account_web_call_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_account_web_call_t == 0) {
            return null;
        }
        return new vx_req_account_web_call_t(vx_message_base_t2vx_req_account_web_call_t, false);
    }

    public static vx_req_aux_capture_audio_start_t vx_message_base_t2vx_req_aux_capture_audio_start_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_aux_capture_audio_start_t = VxClientProxyJNI.vx_message_base_t2vx_req_aux_capture_audio_start_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_aux_capture_audio_start_t == 0) {
            return null;
        }
        return new vx_req_aux_capture_audio_start_t(vx_message_base_t2vx_req_aux_capture_audio_start_t, false);
    }

    public static vx_req_aux_capture_audio_stop_t vx_message_base_t2vx_req_aux_capture_audio_stop_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_aux_capture_audio_stop_t = VxClientProxyJNI.vx_message_base_t2vx_req_aux_capture_audio_stop_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_aux_capture_audio_stop_t == 0) {
            return null;
        }
        return new vx_req_aux_capture_audio_stop_t(vx_message_base_t2vx_req_aux_capture_audio_stop_t, false);
    }

    public static vx_req_aux_connectivity_info_t vx_message_base_t2vx_req_aux_connectivity_info_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_aux_connectivity_info_t = VxClientProxyJNI.vx_message_base_t2vx_req_aux_connectivity_info_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_aux_connectivity_info_t == 0) {
            return null;
        }
        return new vx_req_aux_connectivity_info_t(vx_message_base_t2vx_req_aux_connectivity_info_t, false);
    }

    public static vx_req_aux_create_account_t vx_message_base_t2vx_req_aux_create_account_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_aux_create_account_t = VxClientProxyJNI.vx_message_base_t2vx_req_aux_create_account_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_aux_create_account_t == 0) {
            return null;
        }
        return new vx_req_aux_create_account_t(vx_message_base_t2vx_req_aux_create_account_t, false);
    }

    public static vx_req_aux_deactivate_account_t vx_message_base_t2vx_req_aux_deactivate_account_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_aux_deactivate_account_t = VxClientProxyJNI.vx_message_base_t2vx_req_aux_deactivate_account_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_aux_deactivate_account_t == 0) {
            return null;
        }
        return new vx_req_aux_deactivate_account_t(vx_message_base_t2vx_req_aux_deactivate_account_t, false);
    }

    public static vx_req_aux_get_capture_devices_t vx_message_base_t2vx_req_aux_get_capture_devices_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_aux_get_capture_devices_t = VxClientProxyJNI.vx_message_base_t2vx_req_aux_get_capture_devices_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_aux_get_capture_devices_t == 0) {
            return null;
        }
        return new vx_req_aux_get_capture_devices_t(vx_message_base_t2vx_req_aux_get_capture_devices_t, false);
    }

    public static vx_req_aux_get_mic_level_t vx_message_base_t2vx_req_aux_get_mic_level_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_aux_get_mic_level_t = VxClientProxyJNI.vx_message_base_t2vx_req_aux_get_mic_level_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_aux_get_mic_level_t == 0) {
            return null;
        }
        return new vx_req_aux_get_mic_level_t(vx_message_base_t2vx_req_aux_get_mic_level_t, false);
    }

    public static vx_req_aux_get_render_devices_t vx_message_base_t2vx_req_aux_get_render_devices_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_aux_get_render_devices_t = VxClientProxyJNI.vx_message_base_t2vx_req_aux_get_render_devices_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_aux_get_render_devices_t == 0) {
            return null;
        }
        return new vx_req_aux_get_render_devices_t(vx_message_base_t2vx_req_aux_get_render_devices_t, false);
    }

    public static vx_req_aux_get_speaker_level_t vx_message_base_t2vx_req_aux_get_speaker_level_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_aux_get_speaker_level_t = VxClientProxyJNI.vx_message_base_t2vx_req_aux_get_speaker_level_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_aux_get_speaker_level_t == 0) {
            return null;
        }
        return new vx_req_aux_get_speaker_level_t(vx_message_base_t2vx_req_aux_get_speaker_level_t, false);
    }

    public static vx_req_aux_get_vad_properties_t vx_message_base_t2vx_req_aux_get_vad_properties_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_aux_get_vad_properties_t = VxClientProxyJNI.vx_message_base_t2vx_req_aux_get_vad_properties_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_aux_get_vad_properties_t == 0) {
            return null;
        }
        return new vx_req_aux_get_vad_properties_t(vx_message_base_t2vx_req_aux_get_vad_properties_t, false);
    }

    public static vx_req_aux_global_monitor_keyboard_mouse_t vx_message_base_t2vx_req_aux_global_monitor_keyboard_mouse_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_aux_global_monitor_keyboard_mouse_t = VxClientProxyJNI.vx_message_base_t2vx_req_aux_global_monitor_keyboard_mouse_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_aux_global_monitor_keyboard_mouse_t == 0) {
            return null;
        }
        return new vx_req_aux_global_monitor_keyboard_mouse_t(vx_message_base_t2vx_req_aux_global_monitor_keyboard_mouse_t, false);
    }

    public static vx_req_aux_play_audio_buffer_t vx_message_base_t2vx_req_aux_play_audio_buffer_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_aux_play_audio_buffer_t = VxClientProxyJNI.vx_message_base_t2vx_req_aux_play_audio_buffer_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_aux_play_audio_buffer_t == 0) {
            return null;
        }
        return new vx_req_aux_play_audio_buffer_t(vx_message_base_t2vx_req_aux_play_audio_buffer_t, false);
    }

    public static vx_req_aux_reactivate_account_t vx_message_base_t2vx_req_aux_reactivate_account_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_aux_reactivate_account_t = VxClientProxyJNI.vx_message_base_t2vx_req_aux_reactivate_account_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_aux_reactivate_account_t == 0) {
            return null;
        }
        return new vx_req_aux_reactivate_account_t(vx_message_base_t2vx_req_aux_reactivate_account_t, false);
    }

    public static vx_req_aux_render_audio_modify_t vx_message_base_t2vx_req_aux_render_audio_modify_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_aux_render_audio_modify_t = VxClientProxyJNI.vx_message_base_t2vx_req_aux_render_audio_modify_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_aux_render_audio_modify_t == 0) {
            return null;
        }
        return new vx_req_aux_render_audio_modify_t(vx_message_base_t2vx_req_aux_render_audio_modify_t, false);
    }

    public static vx_req_aux_render_audio_start_t vx_message_base_t2vx_req_aux_render_audio_start_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_aux_render_audio_start_t = VxClientProxyJNI.vx_message_base_t2vx_req_aux_render_audio_start_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_aux_render_audio_start_t == 0) {
            return null;
        }
        return new vx_req_aux_render_audio_start_t(vx_message_base_t2vx_req_aux_render_audio_start_t, false);
    }

    public static vx_req_aux_render_audio_stop_t vx_message_base_t2vx_req_aux_render_audio_stop_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_aux_render_audio_stop_t = VxClientProxyJNI.vx_message_base_t2vx_req_aux_render_audio_stop_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_aux_render_audio_stop_t == 0) {
            return null;
        }
        return new vx_req_aux_render_audio_stop_t(vx_message_base_t2vx_req_aux_render_audio_stop_t, false);
    }

    public static vx_req_aux_reset_password_t vx_message_base_t2vx_req_aux_reset_password_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_aux_reset_password_t = VxClientProxyJNI.vx_message_base_t2vx_req_aux_reset_password_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_aux_reset_password_t == 0) {
            return null;
        }
        return new vx_req_aux_reset_password_t(vx_message_base_t2vx_req_aux_reset_password_t, false);
    }

    public static vx_req_aux_set_capture_device_t vx_message_base_t2vx_req_aux_set_capture_device_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_aux_set_capture_device_t = VxClientProxyJNI.vx_message_base_t2vx_req_aux_set_capture_device_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_aux_set_capture_device_t == 0) {
            return null;
        }
        return new vx_req_aux_set_capture_device_t(vx_message_base_t2vx_req_aux_set_capture_device_t, false);
    }

    public static vx_req_aux_set_idle_timeout_t vx_message_base_t2vx_req_aux_set_idle_timeout_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_aux_set_idle_timeout_t = VxClientProxyJNI.vx_message_base_t2vx_req_aux_set_idle_timeout_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_aux_set_idle_timeout_t == 0) {
            return null;
        }
        return new vx_req_aux_set_idle_timeout_t(vx_message_base_t2vx_req_aux_set_idle_timeout_t, false);
    }

    public static vx_req_aux_set_mic_level_t vx_message_base_t2vx_req_aux_set_mic_level_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_aux_set_mic_level_t = VxClientProxyJNI.vx_message_base_t2vx_req_aux_set_mic_level_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_aux_set_mic_level_t == 0) {
            return null;
        }
        return new vx_req_aux_set_mic_level_t(vx_message_base_t2vx_req_aux_set_mic_level_t, false);
    }

    public static vx_req_aux_set_render_device_t vx_message_base_t2vx_req_aux_set_render_device_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_aux_set_render_device_t = VxClientProxyJNI.vx_message_base_t2vx_req_aux_set_render_device_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_aux_set_render_device_t == 0) {
            return null;
        }
        return new vx_req_aux_set_render_device_t(vx_message_base_t2vx_req_aux_set_render_device_t, false);
    }

    public static vx_req_aux_set_speaker_level_t vx_message_base_t2vx_req_aux_set_speaker_level_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_aux_set_speaker_level_t = VxClientProxyJNI.vx_message_base_t2vx_req_aux_set_speaker_level_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_aux_set_speaker_level_t == 0) {
            return null;
        }
        return new vx_req_aux_set_speaker_level_t(vx_message_base_t2vx_req_aux_set_speaker_level_t, false);
    }

    public static vx_req_aux_set_vad_properties_t vx_message_base_t2vx_req_aux_set_vad_properties_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_aux_set_vad_properties_t = VxClientProxyJNI.vx_message_base_t2vx_req_aux_set_vad_properties_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_aux_set_vad_properties_t == 0) {
            return null;
        }
        return new vx_req_aux_set_vad_properties_t(vx_message_base_t2vx_req_aux_set_vad_properties_t, false);
    }

    public static vx_req_aux_start_buffer_capture_t vx_message_base_t2vx_req_aux_start_buffer_capture_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_aux_start_buffer_capture_t = VxClientProxyJNI.vx_message_base_t2vx_req_aux_start_buffer_capture_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_aux_start_buffer_capture_t == 0) {
            return null;
        }
        return new vx_req_aux_start_buffer_capture_t(vx_message_base_t2vx_req_aux_start_buffer_capture_t, false);
    }

    public static vx_req_channel_ban_user_t vx_message_base_t2vx_req_channel_ban_user_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_channel_ban_user_t = VxClientProxyJNI.vx_message_base_t2vx_req_channel_ban_user_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_channel_ban_user_t == 0) {
            return null;
        }
        return new vx_req_channel_ban_user_t(vx_message_base_t2vx_req_channel_ban_user_t, false);
    }

    public static vx_req_channel_get_banned_users_t vx_message_base_t2vx_req_channel_get_banned_users_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_channel_get_banned_users_t = VxClientProxyJNI.vx_message_base_t2vx_req_channel_get_banned_users_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_channel_get_banned_users_t == 0) {
            return null;
        }
        return new vx_req_channel_get_banned_users_t(vx_message_base_t2vx_req_channel_get_banned_users_t, false);
    }

    public static vx_req_channel_kick_user_t vx_message_base_t2vx_req_channel_kick_user_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_channel_kick_user_t = VxClientProxyJNI.vx_message_base_t2vx_req_channel_kick_user_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_channel_kick_user_t == 0) {
            return null;
        }
        return new vx_req_channel_kick_user_t(vx_message_base_t2vx_req_channel_kick_user_t, false);
    }

    public static vx_req_channel_mute_all_users_t vx_message_base_t2vx_req_channel_mute_all_users_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_channel_mute_all_users_t = VxClientProxyJNI.vx_message_base_t2vx_req_channel_mute_all_users_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_channel_mute_all_users_t == 0) {
            return null;
        }
        return new vx_req_channel_mute_all_users_t(vx_message_base_t2vx_req_channel_mute_all_users_t, false);
    }

    public static vx_req_channel_mute_user_t vx_message_base_t2vx_req_channel_mute_user_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_channel_mute_user_t = VxClientProxyJNI.vx_message_base_t2vx_req_channel_mute_user_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_channel_mute_user_t == 0) {
            return null;
        }
        return new vx_req_channel_mute_user_t(vx_message_base_t2vx_req_channel_mute_user_t, false);
    }

    public static vx_req_channel_set_lock_mode_t vx_message_base_t2vx_req_channel_set_lock_mode_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_channel_set_lock_mode_t = VxClientProxyJNI.vx_message_base_t2vx_req_channel_set_lock_mode_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_channel_set_lock_mode_t == 0) {
            return null;
        }
        return new vx_req_channel_set_lock_mode_t(vx_message_base_t2vx_req_channel_set_lock_mode_t, false);
    }

    public static vx_req_connector_create_t vx_message_base_t2vx_req_connector_create_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_connector_create_t = VxClientProxyJNI.vx_message_base_t2vx_req_connector_create_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_connector_create_t == 0) {
            return null;
        }
        return new vx_req_connector_create_t(vx_message_base_t2vx_req_connector_create_t, false);
    }

    public static vx_req_connector_get_local_audio_info_t vx_message_base_t2vx_req_connector_get_local_audio_info_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_connector_get_local_audio_info_t = VxClientProxyJNI.vx_message_base_t2vx_req_connector_get_local_audio_info_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_connector_get_local_audio_info_t == 0) {
            return null;
        }
        return new vx_req_connector_get_local_audio_info_t(vx_message_base_t2vx_req_connector_get_local_audio_info_t, false);
    }

    public static vx_req_connector_initiate_shutdown_t vx_message_base_t2vx_req_connector_initiate_shutdown_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_connector_initiate_shutdown_t = VxClientProxyJNI.vx_message_base_t2vx_req_connector_initiate_shutdown_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_connector_initiate_shutdown_t == 0) {
            return null;
        }
        return new vx_req_connector_initiate_shutdown_t(vx_message_base_t2vx_req_connector_initiate_shutdown_t, false);
    }

    public static vx_req_connector_mute_local_mic_t vx_message_base_t2vx_req_connector_mute_local_mic_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_connector_mute_local_mic_t = VxClientProxyJNI.vx_message_base_t2vx_req_connector_mute_local_mic_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_connector_mute_local_mic_t == 0) {
            return null;
        }
        return new vx_req_connector_mute_local_mic_t(vx_message_base_t2vx_req_connector_mute_local_mic_t, false);
    }

    public static vx_req_connector_mute_local_speaker_t vx_message_base_t2vx_req_connector_mute_local_speaker_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_connector_mute_local_speaker_t = VxClientProxyJNI.vx_message_base_t2vx_req_connector_mute_local_speaker_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_connector_mute_local_speaker_t == 0) {
            return null;
        }
        return new vx_req_connector_mute_local_speaker_t(vx_message_base_t2vx_req_connector_mute_local_speaker_t, false);
    }

    public static vx_req_connector_set_local_mic_volume_t vx_message_base_t2vx_req_connector_set_local_mic_volume_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_connector_set_local_mic_volume_t = VxClientProxyJNI.vx_message_base_t2vx_req_connector_set_local_mic_volume_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_connector_set_local_mic_volume_t == 0) {
            return null;
        }
        return new vx_req_connector_set_local_mic_volume_t(vx_message_base_t2vx_req_connector_set_local_mic_volume_t, false);
    }

    public static vx_req_connector_set_local_speaker_volume_t vx_message_base_t2vx_req_connector_set_local_speaker_volume_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_connector_set_local_speaker_volume_t = VxClientProxyJNI.vx_message_base_t2vx_req_connector_set_local_speaker_volume_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_connector_set_local_speaker_volume_t == 0) {
            return null;
        }
        return new vx_req_connector_set_local_speaker_volume_t(vx_message_base_t2vx_req_connector_set_local_speaker_volume_t, false);
    }

    public static vx_req_session_channel_invite_user_t vx_message_base_t2vx_req_session_channel_invite_user_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_session_channel_invite_user_t = VxClientProxyJNI.vx_message_base_t2vx_req_session_channel_invite_user_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_session_channel_invite_user_t == 0) {
            return null;
        }
        return new vx_req_session_channel_invite_user_t(vx_message_base_t2vx_req_session_channel_invite_user_t, false);
    }

    public static vx_req_session_create_t vx_message_base_t2vx_req_session_create_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_session_create_t = VxClientProxyJNI.vx_message_base_t2vx_req_session_create_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_session_create_t == 0) {
            return null;
        }
        return new vx_req_session_create_t(vx_message_base_t2vx_req_session_create_t, false);
    }

    public static vx_req_session_media_connect_t vx_message_base_t2vx_req_session_media_connect_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_session_media_connect_t = VxClientProxyJNI.vx_message_base_t2vx_req_session_media_connect_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_session_media_connect_t == 0) {
            return null;
        }
        return new vx_req_session_media_connect_t(vx_message_base_t2vx_req_session_media_connect_t, false);
    }

    public static vx_req_session_media_disconnect_t vx_message_base_t2vx_req_session_media_disconnect_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_session_media_disconnect_t = VxClientProxyJNI.vx_message_base_t2vx_req_session_media_disconnect_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_session_media_disconnect_t == 0) {
            return null;
        }
        return new vx_req_session_media_disconnect_t(vx_message_base_t2vx_req_session_media_disconnect_t, false);
    }

    public static vx_req_session_mute_local_speaker_t vx_message_base_t2vx_req_session_mute_local_speaker_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_session_mute_local_speaker_t = VxClientProxyJNI.vx_message_base_t2vx_req_session_mute_local_speaker_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_session_mute_local_speaker_t == 0) {
            return null;
        }
        return new vx_req_session_mute_local_speaker_t(vx_message_base_t2vx_req_session_mute_local_speaker_t, false);
    }

    public static vx_req_session_send_dtmf_t vx_message_base_t2vx_req_session_send_dtmf_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_session_send_dtmf_t = VxClientProxyJNI.vx_message_base_t2vx_req_session_send_dtmf_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_session_send_dtmf_t == 0) {
            return null;
        }
        return new vx_req_session_send_dtmf_t(vx_message_base_t2vx_req_session_send_dtmf_t, false);
    }

    public static vx_req_session_send_message_t vx_message_base_t2vx_req_session_send_message_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_session_send_message_t = VxClientProxyJNI.vx_message_base_t2vx_req_session_send_message_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_session_send_message_t == 0) {
            return null;
        }
        return new vx_req_session_send_message_t(vx_message_base_t2vx_req_session_send_message_t, false);
    }

    public static vx_req_session_send_notification_t vx_message_base_t2vx_req_session_send_notification_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_session_send_notification_t = VxClientProxyJNI.vx_message_base_t2vx_req_session_send_notification_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_session_send_notification_t == 0) {
            return null;
        }
        return new vx_req_session_send_notification_t(vx_message_base_t2vx_req_session_send_notification_t, false);
    }

    public static vx_req_session_set_3d_position_t vx_message_base_t2vx_req_session_set_3d_position_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_session_set_3d_position_t = VxClientProxyJNI.vx_message_base_t2vx_req_session_set_3d_position_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_session_set_3d_position_t == 0) {
            return null;
        }
        return new vx_req_session_set_3d_position_t(vx_message_base_t2vx_req_session_set_3d_position_t, false);
    }

    public static vx_req_session_set_local_speaker_volume_t vx_message_base_t2vx_req_session_set_local_speaker_volume_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_session_set_local_speaker_volume_t = VxClientProxyJNI.vx_message_base_t2vx_req_session_set_local_speaker_volume_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_session_set_local_speaker_volume_t == 0) {
            return null;
        }
        return new vx_req_session_set_local_speaker_volume_t(vx_message_base_t2vx_req_session_set_local_speaker_volume_t, false);
    }

    public static vx_req_session_set_participant_mute_for_me_t vx_message_base_t2vx_req_session_set_participant_mute_for_me_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_session_set_participant_mute_for_me_t = VxClientProxyJNI.vx_message_base_t2vx_req_session_set_participant_mute_for_me_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_session_set_participant_mute_for_me_t == 0) {
            return null;
        }
        return new vx_req_session_set_participant_mute_for_me_t(vx_message_base_t2vx_req_session_set_participant_mute_for_me_t, false);
    }

    public static vx_req_session_set_participant_volume_for_me_t vx_message_base_t2vx_req_session_set_participant_volume_for_me_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_session_set_participant_volume_for_me_t = VxClientProxyJNI.vx_message_base_t2vx_req_session_set_participant_volume_for_me_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_session_set_participant_volume_for_me_t == 0) {
            return null;
        }
        return new vx_req_session_set_participant_volume_for_me_t(vx_message_base_t2vx_req_session_set_participant_volume_for_me_t, false);
    }

    public static vx_req_session_set_voice_font_t vx_message_base_t2vx_req_session_set_voice_font_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_session_set_voice_font_t = VxClientProxyJNI.vx_message_base_t2vx_req_session_set_voice_font_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_session_set_voice_font_t == 0) {
            return null;
        }
        return new vx_req_session_set_voice_font_t(vx_message_base_t2vx_req_session_set_voice_font_t, false);
    }

    public static vx_req_session_terminate_t vx_message_base_t2vx_req_session_terminate_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_session_terminate_t = VxClientProxyJNI.vx_message_base_t2vx_req_session_terminate_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_session_terminate_t == 0) {
            return null;
        }
        return new vx_req_session_terminate_t(vx_message_base_t2vx_req_session_terminate_t, false);
    }

    public static vx_req_session_text_connect_t vx_message_base_t2vx_req_session_text_connect_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_session_text_connect_t = VxClientProxyJNI.vx_message_base_t2vx_req_session_text_connect_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_session_text_connect_t == 0) {
            return null;
        }
        return new vx_req_session_text_connect_t(vx_message_base_t2vx_req_session_text_connect_t, false);
    }

    public static vx_req_session_text_disconnect_t vx_message_base_t2vx_req_session_text_disconnect_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_session_text_disconnect_t = VxClientProxyJNI.vx_message_base_t2vx_req_session_text_disconnect_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_session_text_disconnect_t == 0) {
            return null;
        }
        return new vx_req_session_text_disconnect_t(vx_message_base_t2vx_req_session_text_disconnect_t, false);
    }

    public static vx_req_sessiongroup_add_session_t vx_message_base_t2vx_req_sessiongroup_add_session_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_sessiongroup_add_session_t = VxClientProxyJNI.vx_message_base_t2vx_req_sessiongroup_add_session_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_sessiongroup_add_session_t == 0) {
            return null;
        }
        return new vx_req_sessiongroup_add_session_t(vx_message_base_t2vx_req_sessiongroup_add_session_t, false);
    }

    public static vx_req_sessiongroup_control_audio_injection_t vx_message_base_t2vx_req_sessiongroup_control_audio_injection_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_sessiongroup_control_audio_injection_t = VxClientProxyJNI.vx_message_base_t2vx_req_sessiongroup_control_audio_injection_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_sessiongroup_control_audio_injection_t == 0) {
            return null;
        }
        return new vx_req_sessiongroup_control_audio_injection_t(vx_message_base_t2vx_req_sessiongroup_control_audio_injection_t, false);
    }

    public static vx_req_sessiongroup_control_playback_t vx_message_base_t2vx_req_sessiongroup_control_playback_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_sessiongroup_control_playback_t = VxClientProxyJNI.vx_message_base_t2vx_req_sessiongroup_control_playback_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_sessiongroup_control_playback_t == 0) {
            return null;
        }
        return new vx_req_sessiongroup_control_playback_t(vx_message_base_t2vx_req_sessiongroup_control_playback_t, false);
    }

    public static vx_req_sessiongroup_control_recording_t vx_message_base_t2vx_req_sessiongroup_control_recording_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_sessiongroup_control_recording_t = VxClientProxyJNI.vx_message_base_t2vx_req_sessiongroup_control_recording_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_sessiongroup_control_recording_t == 0) {
            return null;
        }
        return new vx_req_sessiongroup_control_recording_t(vx_message_base_t2vx_req_sessiongroup_control_recording_t, false);
    }

    public static vx_req_sessiongroup_create_t vx_message_base_t2vx_req_sessiongroup_create_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_sessiongroup_create_t = VxClientProxyJNI.vx_message_base_t2vx_req_sessiongroup_create_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_sessiongroup_create_t == 0) {
            return null;
        }
        return new vx_req_sessiongroup_create_t(vx_message_base_t2vx_req_sessiongroup_create_t, false);
    }

    public static vx_req_sessiongroup_get_stats_t vx_message_base_t2vx_req_sessiongroup_get_stats_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_sessiongroup_get_stats_t = VxClientProxyJNI.vx_message_base_t2vx_req_sessiongroup_get_stats_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_sessiongroup_get_stats_t == 0) {
            return null;
        }
        return new vx_req_sessiongroup_get_stats_t(vx_message_base_t2vx_req_sessiongroup_get_stats_t, false);
    }

    public static vx_req_sessiongroup_remove_session_t vx_message_base_t2vx_req_sessiongroup_remove_session_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_sessiongroup_remove_session_t = VxClientProxyJNI.vx_message_base_t2vx_req_sessiongroup_remove_session_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_sessiongroup_remove_session_t == 0) {
            return null;
        }
        return new vx_req_sessiongroup_remove_session_t(vx_message_base_t2vx_req_sessiongroup_remove_session_t, false);
    }

    public static vx_req_sessiongroup_reset_focus_t vx_message_base_t2vx_req_sessiongroup_reset_focus_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_sessiongroup_reset_focus_t = VxClientProxyJNI.vx_message_base_t2vx_req_sessiongroup_reset_focus_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_sessiongroup_reset_focus_t == 0) {
            return null;
        }
        return new vx_req_sessiongroup_reset_focus_t(vx_message_base_t2vx_req_sessiongroup_reset_focus_t, false);
    }

    public static vx_req_sessiongroup_set_focus_t vx_message_base_t2vx_req_sessiongroup_set_focus_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_sessiongroup_set_focus_t = VxClientProxyJNI.vx_message_base_t2vx_req_sessiongroup_set_focus_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_sessiongroup_set_focus_t == 0) {
            return null;
        }
        return new vx_req_sessiongroup_set_focus_t(vx_message_base_t2vx_req_sessiongroup_set_focus_t, false);
    }

    public static vx_req_sessiongroup_set_playback_options_t vx_message_base_t2vx_req_sessiongroup_set_playback_options_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_sessiongroup_set_playback_options_t = VxClientProxyJNI.vx_message_base_t2vx_req_sessiongroup_set_playback_options_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_sessiongroup_set_playback_options_t == 0) {
            return null;
        }
        return new vx_req_sessiongroup_set_playback_options_t(vx_message_base_t2vx_req_sessiongroup_set_playback_options_t, false);
    }

    public static vx_req_sessiongroup_set_session_3d_position_t vx_message_base_t2vx_req_sessiongroup_set_session_3d_position_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_sessiongroup_set_session_3d_position_t = VxClientProxyJNI.vx_message_base_t2vx_req_sessiongroup_set_session_3d_position_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_sessiongroup_set_session_3d_position_t == 0) {
            return null;
        }
        return new vx_req_sessiongroup_set_session_3d_position_t(vx_message_base_t2vx_req_sessiongroup_set_session_3d_position_t, false);
    }

    public static vx_req_sessiongroup_set_tx_all_sessions_t vx_message_base_t2vx_req_sessiongroup_set_tx_all_sessions_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_sessiongroup_set_tx_all_sessions_t = VxClientProxyJNI.vx_message_base_t2vx_req_sessiongroup_set_tx_all_sessions_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_sessiongroup_set_tx_all_sessions_t == 0) {
            return null;
        }
        return new vx_req_sessiongroup_set_tx_all_sessions_t(vx_message_base_t2vx_req_sessiongroup_set_tx_all_sessions_t, false);
    }

    public static vx_req_sessiongroup_set_tx_no_session_t vx_message_base_t2vx_req_sessiongroup_set_tx_no_session_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_sessiongroup_set_tx_no_session_t = VxClientProxyJNI.vx_message_base_t2vx_req_sessiongroup_set_tx_no_session_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_sessiongroup_set_tx_no_session_t == 0) {
            return null;
        }
        return new vx_req_sessiongroup_set_tx_no_session_t(vx_message_base_t2vx_req_sessiongroup_set_tx_no_session_t, false);
    }

    public static vx_req_sessiongroup_set_tx_session_t vx_message_base_t2vx_req_sessiongroup_set_tx_session_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_sessiongroup_set_tx_session_t = VxClientProxyJNI.vx_message_base_t2vx_req_sessiongroup_set_tx_session_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_sessiongroup_set_tx_session_t == 0) {
            return null;
        }
        return new vx_req_sessiongroup_set_tx_session_t(vx_message_base_t2vx_req_sessiongroup_set_tx_session_t, false);
    }

    public static vx_req_sessiongroup_terminate_t vx_message_base_t2vx_req_sessiongroup_terminate_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_sessiongroup_terminate_t = VxClientProxyJNI.vx_message_base_t2vx_req_sessiongroup_terminate_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_sessiongroup_terminate_t == 0) {
            return null;
        }
        return new vx_req_sessiongroup_terminate_t(vx_message_base_t2vx_req_sessiongroup_terminate_t, false);
    }

    public static vx_req_sessiongroup_unset_focus_t vx_message_base_t2vx_req_sessiongroup_unset_focus_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_req_sessiongroup_unset_focus_t = VxClientProxyJNI.vx_message_base_t2vx_req_sessiongroup_unset_focus_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_req_sessiongroup_unset_focus_t == 0) {
            return null;
        }
        return new vx_req_sessiongroup_unset_focus_t(vx_message_base_t2vx_req_sessiongroup_unset_focus_t, false);
    }

    public static vx_resp_account_anonymous_login_t vx_message_base_t2vx_resp_account_anonymous_login_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_anonymous_login_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_anonymous_login_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_anonymous_login_t == 0) {
            return null;
        }
        return new vx_resp_account_anonymous_login_t(vx_message_base_t2vx_resp_account_anonymous_login_t, false);
    }

    public static vx_resp_account_authtoken_login_t vx_message_base_t2vx_resp_account_authtoken_login_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_authtoken_login_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_authtoken_login_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_authtoken_login_t == 0) {
            return null;
        }
        return new vx_resp_account_authtoken_login_t(vx_message_base_t2vx_resp_account_authtoken_login_t, false);
    }

    public static vx_resp_account_buddy_delete_t vx_message_base_t2vx_resp_account_buddy_delete_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_buddy_delete_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_buddy_delete_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_buddy_delete_t == 0) {
            return null;
        }
        return new vx_resp_account_buddy_delete_t(vx_message_base_t2vx_resp_account_buddy_delete_t, false);
    }

    public static vx_resp_account_buddy_search_t vx_message_base_t2vx_resp_account_buddy_search_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_buddy_search_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_buddy_search_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_buddy_search_t == 0) {
            return null;
        }
        return new vx_resp_account_buddy_search_t(vx_message_base_t2vx_resp_account_buddy_search_t, false);
    }

    public static vx_resp_account_buddy_set_t vx_message_base_t2vx_resp_account_buddy_set_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_buddy_set_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_buddy_set_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_buddy_set_t == 0) {
            return null;
        }
        return new vx_resp_account_buddy_set_t(vx_message_base_t2vx_resp_account_buddy_set_t, false);
    }

    public static vx_resp_account_buddygroup_delete_t vx_message_base_t2vx_resp_account_buddygroup_delete_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_buddygroup_delete_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_buddygroup_delete_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_buddygroup_delete_t == 0) {
            return null;
        }
        return new vx_resp_account_buddygroup_delete_t(vx_message_base_t2vx_resp_account_buddygroup_delete_t, false);
    }

    public static vx_resp_account_buddygroup_set_t vx_message_base_t2vx_resp_account_buddygroup_set_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_buddygroup_set_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_buddygroup_set_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_buddygroup_set_t == 0) {
            return null;
        }
        return new vx_resp_account_buddygroup_set_t(vx_message_base_t2vx_resp_account_buddygroup_set_t, false);
    }

    public static vx_resp_account_channel_add_acl_t vx_message_base_t2vx_resp_account_channel_add_acl_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_channel_add_acl_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_channel_add_acl_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_channel_add_acl_t == 0) {
            return null;
        }
        return new vx_resp_account_channel_add_acl_t(vx_message_base_t2vx_resp_account_channel_add_acl_t, false);
    }

    public static vx_resp_account_channel_add_moderator_t vx_message_base_t2vx_resp_account_channel_add_moderator_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_channel_add_moderator_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_channel_add_moderator_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_channel_add_moderator_t == 0) {
            return null;
        }
        return new vx_resp_account_channel_add_moderator_t(vx_message_base_t2vx_resp_account_channel_add_moderator_t, false);
    }

    public static vx_resp_account_channel_change_owner_t vx_message_base_t2vx_resp_account_channel_change_owner_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_channel_change_owner_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_channel_change_owner_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_channel_change_owner_t == 0) {
            return null;
        }
        return new vx_resp_account_channel_change_owner_t(vx_message_base_t2vx_resp_account_channel_change_owner_t, false);
    }

    public static vx_resp_account_channel_create_t vx_message_base_t2vx_resp_account_channel_create_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_channel_create_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_channel_create_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_channel_create_t == 0) {
            return null;
        }
        return new vx_resp_account_channel_create_t(vx_message_base_t2vx_resp_account_channel_create_t, false);
    }

    public static vx_resp_account_channel_delete_t vx_message_base_t2vx_resp_account_channel_delete_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_channel_delete_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_channel_delete_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_channel_delete_t == 0) {
            return null;
        }
        return new vx_resp_account_channel_delete_t(vx_message_base_t2vx_resp_account_channel_delete_t, false);
    }

    public static vx_resp_account_channel_favorite_delete_t vx_message_base_t2vx_resp_account_channel_favorite_delete_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_channel_favorite_delete_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_channel_favorite_delete_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_channel_favorite_delete_t == 0) {
            return null;
        }
        return new vx_resp_account_channel_favorite_delete_t(vx_message_base_t2vx_resp_account_channel_favorite_delete_t, false);
    }

    public static vx_resp_account_channel_favorite_group_delete_t vx_message_base_t2vx_resp_account_channel_favorite_group_delete_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_channel_favorite_group_delete_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_channel_favorite_group_delete_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_channel_favorite_group_delete_t == 0) {
            return null;
        }
        return new vx_resp_account_channel_favorite_group_delete_t(vx_message_base_t2vx_resp_account_channel_favorite_group_delete_t, false);
    }

    public static vx_resp_account_channel_favorite_group_set_t vx_message_base_t2vx_resp_account_channel_favorite_group_set_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_channel_favorite_group_set_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_channel_favorite_group_set_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_channel_favorite_group_set_t == 0) {
            return null;
        }
        return new vx_resp_account_channel_favorite_group_set_t(vx_message_base_t2vx_resp_account_channel_favorite_group_set_t, false);
    }

    public static vx_resp_account_channel_favorite_set_t vx_message_base_t2vx_resp_account_channel_favorite_set_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_channel_favorite_set_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_channel_favorite_set_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_channel_favorite_set_t == 0) {
            return null;
        }
        return new vx_resp_account_channel_favorite_set_t(vx_message_base_t2vx_resp_account_channel_favorite_set_t, false);
    }

    public static vx_resp_account_channel_favorites_get_list_t vx_message_base_t2vx_resp_account_channel_favorites_get_list_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_channel_favorites_get_list_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_channel_favorites_get_list_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_channel_favorites_get_list_t == 0) {
            return null;
        }
        return new vx_resp_account_channel_favorites_get_list_t(vx_message_base_t2vx_resp_account_channel_favorites_get_list_t, false);
    }

    public static vx_resp_account_channel_get_acl_t vx_message_base_t2vx_resp_account_channel_get_acl_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_channel_get_acl_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_channel_get_acl_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_channel_get_acl_t == 0) {
            return null;
        }
        return new vx_resp_account_channel_get_acl_t(vx_message_base_t2vx_resp_account_channel_get_acl_t, false);
    }

    public static vx_resp_account_channel_get_info_t vx_message_base_t2vx_resp_account_channel_get_info_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_channel_get_info_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_channel_get_info_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_channel_get_info_t == 0) {
            return null;
        }
        return new vx_resp_account_channel_get_info_t(vx_message_base_t2vx_resp_account_channel_get_info_t, false);
    }

    public static vx_resp_account_channel_get_moderators_t vx_message_base_t2vx_resp_account_channel_get_moderators_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_channel_get_moderators_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_channel_get_moderators_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_channel_get_moderators_t == 0) {
            return null;
        }
        return new vx_resp_account_channel_get_moderators_t(vx_message_base_t2vx_resp_account_channel_get_moderators_t, false);
    }

    public static vx_resp_account_channel_get_participants_t vx_message_base_t2vx_resp_account_channel_get_participants_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_channel_get_participants_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_channel_get_participants_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_channel_get_participants_t == 0) {
            return null;
        }
        return new vx_resp_account_channel_get_participants_t(vx_message_base_t2vx_resp_account_channel_get_participants_t, false);
    }

    public static vx_resp_account_channel_remove_acl_t vx_message_base_t2vx_resp_account_channel_remove_acl_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_channel_remove_acl_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_channel_remove_acl_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_channel_remove_acl_t == 0) {
            return null;
        }
        return new vx_resp_account_channel_remove_acl_t(vx_message_base_t2vx_resp_account_channel_remove_acl_t, false);
    }

    public static vx_resp_account_channel_remove_moderator_t vx_message_base_t2vx_resp_account_channel_remove_moderator_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_channel_remove_moderator_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_channel_remove_moderator_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_channel_remove_moderator_t == 0) {
            return null;
        }
        return new vx_resp_account_channel_remove_moderator_t(vx_message_base_t2vx_resp_account_channel_remove_moderator_t, false);
    }

    public static vx_resp_account_channel_search_t vx_message_base_t2vx_resp_account_channel_search_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_channel_search_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_channel_search_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_channel_search_t == 0) {
            return null;
        }
        return new vx_resp_account_channel_search_t(vx_message_base_t2vx_resp_account_channel_search_t, false);
    }

    public static vx_resp_account_channel_update_t vx_message_base_t2vx_resp_account_channel_update_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_channel_update_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_channel_update_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_channel_update_t == 0) {
            return null;
        }
        return new vx_resp_account_channel_update_t(vx_message_base_t2vx_resp_account_channel_update_t, false);
    }

    public static vx_resp_account_create_auto_accept_rule_t vx_message_base_t2vx_resp_account_create_auto_accept_rule_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_create_auto_accept_rule_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_create_auto_accept_rule_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_create_auto_accept_rule_t == 0) {
            return null;
        }
        return new vx_resp_account_create_auto_accept_rule_t(vx_message_base_t2vx_resp_account_create_auto_accept_rule_t, false);
    }

    public static vx_resp_account_create_block_rule_t vx_message_base_t2vx_resp_account_create_block_rule_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_create_block_rule_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_create_block_rule_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_create_block_rule_t == 0) {
            return null;
        }
        return new vx_resp_account_create_block_rule_t(vx_message_base_t2vx_resp_account_create_block_rule_t, false);
    }

    public static vx_resp_account_delete_auto_accept_rule_t vx_message_base_t2vx_resp_account_delete_auto_accept_rule_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_delete_auto_accept_rule_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_delete_auto_accept_rule_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_delete_auto_accept_rule_t == 0) {
            return null;
        }
        return new vx_resp_account_delete_auto_accept_rule_t(vx_message_base_t2vx_resp_account_delete_auto_accept_rule_t, false);
    }

    public static vx_resp_account_delete_block_rule_t vx_message_base_t2vx_resp_account_delete_block_rule_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_delete_block_rule_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_delete_block_rule_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_delete_block_rule_t == 0) {
            return null;
        }
        return new vx_resp_account_delete_block_rule_t(vx_message_base_t2vx_resp_account_delete_block_rule_t, false);
    }

    public static vx_resp_account_get_account_t vx_message_base_t2vx_resp_account_get_account_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_get_account_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_get_account_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_get_account_t == 0) {
            return null;
        }
        return new vx_resp_account_get_account_t(vx_message_base_t2vx_resp_account_get_account_t, false);
    }

    public static vx_resp_account_get_session_fonts_t vx_message_base_t2vx_resp_account_get_session_fonts_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_get_session_fonts_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_get_session_fonts_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_get_session_fonts_t == 0) {
            return null;
        }
        return new vx_resp_account_get_session_fonts_t(vx_message_base_t2vx_resp_account_get_session_fonts_t, false);
    }

    public static vx_resp_account_get_template_fonts_t vx_message_base_t2vx_resp_account_get_template_fonts_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_get_template_fonts_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_get_template_fonts_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_get_template_fonts_t == 0) {
            return null;
        }
        return new vx_resp_account_get_template_fonts_t(vx_message_base_t2vx_resp_account_get_template_fonts_t, false);
    }

    public static vx_resp_account_list_auto_accept_rules_t vx_message_base_t2vx_resp_account_list_auto_accept_rules_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_list_auto_accept_rules_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_list_auto_accept_rules_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_list_auto_accept_rules_t == 0) {
            return null;
        }
        return new vx_resp_account_list_auto_accept_rules_t(vx_message_base_t2vx_resp_account_list_auto_accept_rules_t, false);
    }

    public static vx_resp_account_list_block_rules_t vx_message_base_t2vx_resp_account_list_block_rules_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_list_block_rules_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_list_block_rules_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_list_block_rules_t == 0) {
            return null;
        }
        return new vx_resp_account_list_block_rules_t(vx_message_base_t2vx_resp_account_list_block_rules_t, false);
    }

    public static vx_resp_account_list_buddies_and_groups_t vx_message_base_t2vx_resp_account_list_buddies_and_groups_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_list_buddies_and_groups_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_list_buddies_and_groups_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_list_buddies_and_groups_t == 0) {
            return null;
        }
        return new vx_resp_account_list_buddies_and_groups_t(vx_message_base_t2vx_resp_account_list_buddies_and_groups_t, false);
    }

    public static vx_resp_account_login_t vx_message_base_t2vx_resp_account_login_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_login_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_login_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_login_t == 0) {
            return null;
        }
        return new vx_resp_account_login_t(vx_message_base_t2vx_resp_account_login_t, false);
    }

    public static vx_resp_account_logout_t vx_message_base_t2vx_resp_account_logout_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_logout_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_logout_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_logout_t == 0) {
            return null;
        }
        return new vx_resp_account_logout_t(vx_message_base_t2vx_resp_account_logout_t, false);
    }

    public static vx_resp_account_post_crash_dump_t vx_message_base_t2vx_resp_account_post_crash_dump_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_post_crash_dump_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_post_crash_dump_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_post_crash_dump_t == 0) {
            return null;
        }
        return new vx_resp_account_post_crash_dump_t(vx_message_base_t2vx_resp_account_post_crash_dump_t, false);
    }

    public static vx_resp_account_send_message_t vx_message_base_t2vx_resp_account_send_message_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_send_message_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_send_message_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_send_message_t == 0) {
            return null;
        }
        return new vx_resp_account_send_message_t(vx_message_base_t2vx_resp_account_send_message_t, false);
    }

    public static vx_resp_account_send_sms_t vx_message_base_t2vx_resp_account_send_sms_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_send_sms_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_send_sms_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_send_sms_t == 0) {
            return null;
        }
        return new vx_resp_account_send_sms_t(vx_message_base_t2vx_resp_account_send_sms_t, false);
    }

    public static vx_resp_account_send_subscription_reply_t vx_message_base_t2vx_resp_account_send_subscription_reply_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_send_subscription_reply_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_send_subscription_reply_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_send_subscription_reply_t == 0) {
            return null;
        }
        return new vx_resp_account_send_subscription_reply_t(vx_message_base_t2vx_resp_account_send_subscription_reply_t, false);
    }

    public static vx_resp_account_send_user_app_data_t vx_message_base_t2vx_resp_account_send_user_app_data_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_send_user_app_data_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_send_user_app_data_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_send_user_app_data_t == 0) {
            return null;
        }
        return new vx_resp_account_send_user_app_data_t(vx_message_base_t2vx_resp_account_send_user_app_data_t, false);
    }

    public static vx_resp_account_set_login_properties_t vx_message_base_t2vx_resp_account_set_login_properties_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_set_login_properties_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_set_login_properties_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_set_login_properties_t == 0) {
            return null;
        }
        return new vx_resp_account_set_login_properties_t(vx_message_base_t2vx_resp_account_set_login_properties_t, false);
    }

    public static vx_resp_account_set_presence_t vx_message_base_t2vx_resp_account_set_presence_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_set_presence_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_set_presence_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_set_presence_t == 0) {
            return null;
        }
        return new vx_resp_account_set_presence_t(vx_message_base_t2vx_resp_account_set_presence_t, false);
    }

    public static vx_resp_account_update_account_t vx_message_base_t2vx_resp_account_update_account_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_update_account_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_update_account_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_update_account_t == 0) {
            return null;
        }
        return new vx_resp_account_update_account_t(vx_message_base_t2vx_resp_account_update_account_t, false);
    }

    public static vx_resp_account_web_call_t vx_message_base_t2vx_resp_account_web_call_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_account_web_call_t = VxClientProxyJNI.vx_message_base_t2vx_resp_account_web_call_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_account_web_call_t == 0) {
            return null;
        }
        return new vx_resp_account_web_call_t(vx_message_base_t2vx_resp_account_web_call_t, false);
    }

    public static vx_resp_aux_capture_audio_start_t vx_message_base_t2vx_resp_aux_capture_audio_start_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_capture_audio_start_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_capture_audio_start_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_capture_audio_start_t == 0) {
            return null;
        }
        return new vx_resp_aux_capture_audio_start_t(vx_message_base_t2vx_resp_aux_capture_audio_start_t, false);
    }

    public static vx_resp_aux_capture_audio_stop_t vx_message_base_t2vx_resp_aux_capture_audio_stop_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_capture_audio_stop_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_capture_audio_stop_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_capture_audio_stop_t == 0) {
            return null;
        }
        return new vx_resp_aux_capture_audio_stop_t(vx_message_base_t2vx_resp_aux_capture_audio_stop_t, false);
    }

    public static vx_resp_aux_connectivity_info_t vx_message_base_t2vx_resp_aux_connectivity_info_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_connectivity_info_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_connectivity_info_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_connectivity_info_t == 0) {
            return null;
        }
        return new vx_resp_aux_connectivity_info_t(vx_message_base_t2vx_resp_aux_connectivity_info_t, false);
    }

    public static vx_resp_aux_create_account_t vx_message_base_t2vx_resp_aux_create_account_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_create_account_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_create_account_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_create_account_t == 0) {
            return null;
        }
        return new vx_resp_aux_create_account_t(vx_message_base_t2vx_resp_aux_create_account_t, false);
    }

    public static vx_resp_aux_deactivate_account_t vx_message_base_t2vx_resp_aux_deactivate_account_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_deactivate_account_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_deactivate_account_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_deactivate_account_t == 0) {
            return null;
        }
        return new vx_resp_aux_deactivate_account_t(vx_message_base_t2vx_resp_aux_deactivate_account_t, false);
    }

    public static vx_resp_aux_diagnostic_state_dump_t vx_message_base_t2vx_resp_aux_diagnostic_state_dump_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_diagnostic_state_dump_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_diagnostic_state_dump_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_diagnostic_state_dump_t == 0) {
            return null;
        }
        return new vx_resp_aux_diagnostic_state_dump_t(vx_message_base_t2vx_resp_aux_diagnostic_state_dump_t, false);
    }

    public static vx_resp_aux_get_capture_devices_t vx_message_base_t2vx_resp_aux_get_capture_devices_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_get_capture_devices_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_get_capture_devices_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_get_capture_devices_t == 0) {
            return null;
        }
        return new vx_resp_aux_get_capture_devices_t(vx_message_base_t2vx_resp_aux_get_capture_devices_t, false);
    }

    public static vx_resp_aux_get_mic_level_t vx_message_base_t2vx_resp_aux_get_mic_level_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_get_mic_level_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_get_mic_level_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_get_mic_level_t == 0) {
            return null;
        }
        return new vx_resp_aux_get_mic_level_t(vx_message_base_t2vx_resp_aux_get_mic_level_t, false);
    }

    public static vx_resp_aux_get_render_devices_t vx_message_base_t2vx_resp_aux_get_render_devices_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_get_render_devices_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_get_render_devices_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_get_render_devices_t == 0) {
            return null;
        }
        return new vx_resp_aux_get_render_devices_t(vx_message_base_t2vx_resp_aux_get_render_devices_t, false);
    }

    public static vx_resp_aux_get_speaker_level_t vx_message_base_t2vx_resp_aux_get_speaker_level_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_get_speaker_level_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_get_speaker_level_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_get_speaker_level_t == 0) {
            return null;
        }
        return new vx_resp_aux_get_speaker_level_t(vx_message_base_t2vx_resp_aux_get_speaker_level_t, false);
    }

    public static vx_resp_aux_get_vad_properties_t vx_message_base_t2vx_resp_aux_get_vad_properties_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_get_vad_properties_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_get_vad_properties_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_get_vad_properties_t == 0) {
            return null;
        }
        return new vx_resp_aux_get_vad_properties_t(vx_message_base_t2vx_resp_aux_get_vad_properties_t, false);
    }

    public static vx_resp_aux_global_monitor_keyboard_mouse_t vx_message_base_t2vx_resp_aux_global_monitor_keyboard_mouse_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_global_monitor_keyboard_mouse_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_global_monitor_keyboard_mouse_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_global_monitor_keyboard_mouse_t == 0) {
            return null;
        }
        return new vx_resp_aux_global_monitor_keyboard_mouse_t(vx_message_base_t2vx_resp_aux_global_monitor_keyboard_mouse_t, false);
    }

    public static vx_resp_aux_play_audio_buffer_t vx_message_base_t2vx_resp_aux_play_audio_buffer_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_play_audio_buffer_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_play_audio_buffer_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_play_audio_buffer_t == 0) {
            return null;
        }
        return new vx_resp_aux_play_audio_buffer_t(vx_message_base_t2vx_resp_aux_play_audio_buffer_t, false);
    }

    public static vx_resp_aux_reactivate_account_t vx_message_base_t2vx_resp_aux_reactivate_account_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_reactivate_account_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_reactivate_account_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_reactivate_account_t == 0) {
            return null;
        }
        return new vx_resp_aux_reactivate_account_t(vx_message_base_t2vx_resp_aux_reactivate_account_t, false);
    }

    public static vx_resp_aux_render_audio_modify_t vx_message_base_t2vx_resp_aux_render_audio_modify_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_render_audio_modify_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_render_audio_modify_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_render_audio_modify_t == 0) {
            return null;
        }
        return new vx_resp_aux_render_audio_modify_t(vx_message_base_t2vx_resp_aux_render_audio_modify_t, false);
    }

    public static vx_resp_aux_render_audio_start_t vx_message_base_t2vx_resp_aux_render_audio_start_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_render_audio_start_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_render_audio_start_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_render_audio_start_t == 0) {
            return null;
        }
        return new vx_resp_aux_render_audio_start_t(vx_message_base_t2vx_resp_aux_render_audio_start_t, false);
    }

    public static vx_resp_aux_render_audio_stop_t vx_message_base_t2vx_resp_aux_render_audio_stop_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_render_audio_stop_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_render_audio_stop_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_render_audio_stop_t == 0) {
            return null;
        }
        return new vx_resp_aux_render_audio_stop_t(vx_message_base_t2vx_resp_aux_render_audio_stop_t, false);
    }

    public static vx_resp_aux_reset_password_t vx_message_base_t2vx_resp_aux_reset_password_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_reset_password_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_reset_password_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_reset_password_t == 0) {
            return null;
        }
        return new vx_resp_aux_reset_password_t(vx_message_base_t2vx_resp_aux_reset_password_t, false);
    }

    public static vx_resp_aux_set_capture_device_t vx_message_base_t2vx_resp_aux_set_capture_device_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_set_capture_device_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_set_capture_device_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_set_capture_device_t == 0) {
            return null;
        }
        return new vx_resp_aux_set_capture_device_t(vx_message_base_t2vx_resp_aux_set_capture_device_t, false);
    }

    public static vx_resp_aux_set_idle_timeout_t vx_message_base_t2vx_resp_aux_set_idle_timeout_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_set_idle_timeout_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_set_idle_timeout_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_set_idle_timeout_t == 0) {
            return null;
        }
        return new vx_resp_aux_set_idle_timeout_t(vx_message_base_t2vx_resp_aux_set_idle_timeout_t, false);
    }

    public static vx_resp_aux_set_mic_level_t vx_message_base_t2vx_resp_aux_set_mic_level_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_set_mic_level_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_set_mic_level_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_set_mic_level_t == 0) {
            return null;
        }
        return new vx_resp_aux_set_mic_level_t(vx_message_base_t2vx_resp_aux_set_mic_level_t, false);
    }

    public static vx_resp_aux_set_render_device_t vx_message_base_t2vx_resp_aux_set_render_device_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_set_render_device_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_set_render_device_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_set_render_device_t == 0) {
            return null;
        }
        return new vx_resp_aux_set_render_device_t(vx_message_base_t2vx_resp_aux_set_render_device_t, false);
    }

    public static vx_resp_aux_set_speaker_level_t vx_message_base_t2vx_resp_aux_set_speaker_level_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_set_speaker_level_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_set_speaker_level_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_set_speaker_level_t == 0) {
            return null;
        }
        return new vx_resp_aux_set_speaker_level_t(vx_message_base_t2vx_resp_aux_set_speaker_level_t, false);
    }

    public static vx_resp_aux_set_vad_properties_t vx_message_base_t2vx_resp_aux_set_vad_properties_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_set_vad_properties_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_set_vad_properties_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_set_vad_properties_t == 0) {
            return null;
        }
        return new vx_resp_aux_set_vad_properties_t(vx_message_base_t2vx_resp_aux_set_vad_properties_t, false);
    }

    public static vx_resp_aux_start_buffer_capture_t vx_message_base_t2vx_resp_aux_start_buffer_capture_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_aux_start_buffer_capture_t = VxClientProxyJNI.vx_message_base_t2vx_resp_aux_start_buffer_capture_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_aux_start_buffer_capture_t == 0) {
            return null;
        }
        return new vx_resp_aux_start_buffer_capture_t(vx_message_base_t2vx_resp_aux_start_buffer_capture_t, false);
    }

    public static vx_resp_channel_ban_user_t vx_message_base_t2vx_resp_channel_ban_user_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_channel_ban_user_t = VxClientProxyJNI.vx_message_base_t2vx_resp_channel_ban_user_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_channel_ban_user_t == 0) {
            return null;
        }
        return new vx_resp_channel_ban_user_t(vx_message_base_t2vx_resp_channel_ban_user_t, false);
    }

    public static vx_resp_channel_get_banned_users_t vx_message_base_t2vx_resp_channel_get_banned_users_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_channel_get_banned_users_t = VxClientProxyJNI.vx_message_base_t2vx_resp_channel_get_banned_users_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_channel_get_banned_users_t == 0) {
            return null;
        }
        return new vx_resp_channel_get_banned_users_t(vx_message_base_t2vx_resp_channel_get_banned_users_t, false);
    }

    public static vx_resp_channel_kick_user_t vx_message_base_t2vx_resp_channel_kick_user_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_channel_kick_user_t = VxClientProxyJNI.vx_message_base_t2vx_resp_channel_kick_user_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_channel_kick_user_t == 0) {
            return null;
        }
        return new vx_resp_channel_kick_user_t(vx_message_base_t2vx_resp_channel_kick_user_t, false);
    }

    public static vx_resp_channel_mute_all_users_t vx_message_base_t2vx_resp_channel_mute_all_users_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_channel_mute_all_users_t = VxClientProxyJNI.vx_message_base_t2vx_resp_channel_mute_all_users_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_channel_mute_all_users_t == 0) {
            return null;
        }
        return new vx_resp_channel_mute_all_users_t(vx_message_base_t2vx_resp_channel_mute_all_users_t, false);
    }

    public static vx_resp_channel_mute_user_t vx_message_base_t2vx_resp_channel_mute_user_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_channel_mute_user_t = VxClientProxyJNI.vx_message_base_t2vx_resp_channel_mute_user_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_channel_mute_user_t == 0) {
            return null;
        }
        return new vx_resp_channel_mute_user_t(vx_message_base_t2vx_resp_channel_mute_user_t, false);
    }

    public static vx_resp_channel_set_lock_mode_t vx_message_base_t2vx_resp_channel_set_lock_mode_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_channel_set_lock_mode_t = VxClientProxyJNI.vx_message_base_t2vx_resp_channel_set_lock_mode_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_channel_set_lock_mode_t == 0) {
            return null;
        }
        return new vx_resp_channel_set_lock_mode_t(vx_message_base_t2vx_resp_channel_set_lock_mode_t, false);
    }

    public static vx_resp_connector_create_t vx_message_base_t2vx_resp_connector_create_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_connector_create_t = VxClientProxyJNI.vx_message_base_t2vx_resp_connector_create_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_connector_create_t == 0) {
            return null;
        }
        return new vx_resp_connector_create_t(vx_message_base_t2vx_resp_connector_create_t, false);
    }

    public static vx_resp_connector_get_local_audio_info_t vx_message_base_t2vx_resp_connector_get_local_audio_info_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_connector_get_local_audio_info_t = VxClientProxyJNI.vx_message_base_t2vx_resp_connector_get_local_audio_info_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_connector_get_local_audio_info_t == 0) {
            return null;
        }
        return new vx_resp_connector_get_local_audio_info_t(vx_message_base_t2vx_resp_connector_get_local_audio_info_t, false);
    }

    public static vx_resp_connector_initiate_shutdown_t vx_message_base_t2vx_resp_connector_initiate_shutdown_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_connector_initiate_shutdown_t = VxClientProxyJNI.vx_message_base_t2vx_resp_connector_initiate_shutdown_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_connector_initiate_shutdown_t == 0) {
            return null;
        }
        return new vx_resp_connector_initiate_shutdown_t(vx_message_base_t2vx_resp_connector_initiate_shutdown_t, false);
    }

    public static vx_resp_connector_mute_local_mic_t vx_message_base_t2vx_resp_connector_mute_local_mic_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_connector_mute_local_mic_t = VxClientProxyJNI.vx_message_base_t2vx_resp_connector_mute_local_mic_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_connector_mute_local_mic_t == 0) {
            return null;
        }
        return new vx_resp_connector_mute_local_mic_t(vx_message_base_t2vx_resp_connector_mute_local_mic_t, false);
    }

    public static vx_resp_connector_mute_local_speaker_t vx_message_base_t2vx_resp_connector_mute_local_speaker_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_connector_mute_local_speaker_t = VxClientProxyJNI.vx_message_base_t2vx_resp_connector_mute_local_speaker_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_connector_mute_local_speaker_t == 0) {
            return null;
        }
        return new vx_resp_connector_mute_local_speaker_t(vx_message_base_t2vx_resp_connector_mute_local_speaker_t, false);
    }

    public static vx_resp_connector_set_local_mic_volume_t vx_message_base_t2vx_resp_connector_set_local_mic_volume_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_connector_set_local_mic_volume_t = VxClientProxyJNI.vx_message_base_t2vx_resp_connector_set_local_mic_volume_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_connector_set_local_mic_volume_t == 0) {
            return null;
        }
        return new vx_resp_connector_set_local_mic_volume_t(vx_message_base_t2vx_resp_connector_set_local_mic_volume_t, false);
    }

    public static vx_resp_connector_set_local_speaker_volume_t vx_message_base_t2vx_resp_connector_set_local_speaker_volume_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_connector_set_local_speaker_volume_t = VxClientProxyJNI.vx_message_base_t2vx_resp_connector_set_local_speaker_volume_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_connector_set_local_speaker_volume_t == 0) {
            return null;
        }
        return new vx_resp_connector_set_local_speaker_volume_t(vx_message_base_t2vx_resp_connector_set_local_speaker_volume_t, false);
    }

    public static vx_resp_session_channel_invite_user_t vx_message_base_t2vx_resp_session_channel_invite_user_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_session_channel_invite_user_t = VxClientProxyJNI.vx_message_base_t2vx_resp_session_channel_invite_user_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_session_channel_invite_user_t == 0) {
            return null;
        }
        return new vx_resp_session_channel_invite_user_t(vx_message_base_t2vx_resp_session_channel_invite_user_t, false);
    }

    public static vx_resp_session_create_t vx_message_base_t2vx_resp_session_create_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_session_create_t = VxClientProxyJNI.vx_message_base_t2vx_resp_session_create_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_session_create_t == 0) {
            return null;
        }
        return new vx_resp_session_create_t(vx_message_base_t2vx_resp_session_create_t, false);
    }

    public static vx_resp_session_media_connect_t vx_message_base_t2vx_resp_session_media_connect_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_session_media_connect_t = VxClientProxyJNI.vx_message_base_t2vx_resp_session_media_connect_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_session_media_connect_t == 0) {
            return null;
        }
        return new vx_resp_session_media_connect_t(vx_message_base_t2vx_resp_session_media_connect_t, false);
    }

    public static vx_resp_session_media_disconnect_t vx_message_base_t2vx_resp_session_media_disconnect_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_session_media_disconnect_t = VxClientProxyJNI.vx_message_base_t2vx_resp_session_media_disconnect_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_session_media_disconnect_t == 0) {
            return null;
        }
        return new vx_resp_session_media_disconnect_t(vx_message_base_t2vx_resp_session_media_disconnect_t, false);
    }

    public static vx_resp_session_mute_local_speaker_t vx_message_base_t2vx_resp_session_mute_local_speaker_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_session_mute_local_speaker_t = VxClientProxyJNI.vx_message_base_t2vx_resp_session_mute_local_speaker_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_session_mute_local_speaker_t == 0) {
            return null;
        }
        return new vx_resp_session_mute_local_speaker_t(vx_message_base_t2vx_resp_session_mute_local_speaker_t, false);
    }

    public static vx_resp_session_send_dtmf_t vx_message_base_t2vx_resp_session_send_dtmf_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_session_send_dtmf_t = VxClientProxyJNI.vx_message_base_t2vx_resp_session_send_dtmf_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_session_send_dtmf_t == 0) {
            return null;
        }
        return new vx_resp_session_send_dtmf_t(vx_message_base_t2vx_resp_session_send_dtmf_t, false);
    }

    public static vx_resp_session_send_message_t vx_message_base_t2vx_resp_session_send_message_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_session_send_message_t = VxClientProxyJNI.vx_message_base_t2vx_resp_session_send_message_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_session_send_message_t == 0) {
            return null;
        }
        return new vx_resp_session_send_message_t(vx_message_base_t2vx_resp_session_send_message_t, false);
    }

    public static vx_resp_session_send_notification_t vx_message_base_t2vx_resp_session_send_notification_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_session_send_notification_t = VxClientProxyJNI.vx_message_base_t2vx_resp_session_send_notification_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_session_send_notification_t == 0) {
            return null;
        }
        return new vx_resp_session_send_notification_t(vx_message_base_t2vx_resp_session_send_notification_t, false);
    }

    public static vx_resp_session_set_3d_position_t vx_message_base_t2vx_resp_session_set_3d_position_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_session_set_3d_position_t = VxClientProxyJNI.vx_message_base_t2vx_resp_session_set_3d_position_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_session_set_3d_position_t == 0) {
            return null;
        }
        return new vx_resp_session_set_3d_position_t(vx_message_base_t2vx_resp_session_set_3d_position_t, false);
    }

    public static vx_resp_session_set_local_speaker_volume_t vx_message_base_t2vx_resp_session_set_local_speaker_volume_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_session_set_local_speaker_volume_t = VxClientProxyJNI.vx_message_base_t2vx_resp_session_set_local_speaker_volume_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_session_set_local_speaker_volume_t == 0) {
            return null;
        }
        return new vx_resp_session_set_local_speaker_volume_t(vx_message_base_t2vx_resp_session_set_local_speaker_volume_t, false);
    }

    public static vx_resp_session_set_participant_mute_for_me_t vx_message_base_t2vx_resp_session_set_participant_mute_for_me_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_session_set_participant_mute_for_me_t = VxClientProxyJNI.vx_message_base_t2vx_resp_session_set_participant_mute_for_me_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_session_set_participant_mute_for_me_t == 0) {
            return null;
        }
        return new vx_resp_session_set_participant_mute_for_me_t(vx_message_base_t2vx_resp_session_set_participant_mute_for_me_t, false);
    }

    public static vx_resp_session_set_participant_volume_for_me_t vx_message_base_t2vx_resp_session_set_participant_volume_for_me_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_session_set_participant_volume_for_me_t = VxClientProxyJNI.vx_message_base_t2vx_resp_session_set_participant_volume_for_me_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_session_set_participant_volume_for_me_t == 0) {
            return null;
        }
        return new vx_resp_session_set_participant_volume_for_me_t(vx_message_base_t2vx_resp_session_set_participant_volume_for_me_t, false);
    }

    public static vx_resp_session_set_voice_font_t vx_message_base_t2vx_resp_session_set_voice_font_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_session_set_voice_font_t = VxClientProxyJNI.vx_message_base_t2vx_resp_session_set_voice_font_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_session_set_voice_font_t == 0) {
            return null;
        }
        return new vx_resp_session_set_voice_font_t(vx_message_base_t2vx_resp_session_set_voice_font_t, false);
    }

    public static vx_resp_session_terminate_t vx_message_base_t2vx_resp_session_terminate_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_session_terminate_t = VxClientProxyJNI.vx_message_base_t2vx_resp_session_terminate_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_session_terminate_t == 0) {
            return null;
        }
        return new vx_resp_session_terminate_t(vx_message_base_t2vx_resp_session_terminate_t, false);
    }

    public static vx_resp_session_text_connect_t vx_message_base_t2vx_resp_session_text_connect_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_session_text_connect_t = VxClientProxyJNI.vx_message_base_t2vx_resp_session_text_connect_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_session_text_connect_t == 0) {
            return null;
        }
        return new vx_resp_session_text_connect_t(vx_message_base_t2vx_resp_session_text_connect_t, false);
    }

    public static vx_resp_session_text_disconnect_t vx_message_base_t2vx_resp_session_text_disconnect_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_session_text_disconnect_t = VxClientProxyJNI.vx_message_base_t2vx_resp_session_text_disconnect_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_session_text_disconnect_t == 0) {
            return null;
        }
        return new vx_resp_session_text_disconnect_t(vx_message_base_t2vx_resp_session_text_disconnect_t, false);
    }

    public static vx_resp_sessiongroup_add_session_t vx_message_base_t2vx_resp_sessiongroup_add_session_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_sessiongroup_add_session_t = VxClientProxyJNI.vx_message_base_t2vx_resp_sessiongroup_add_session_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_sessiongroup_add_session_t == 0) {
            return null;
        }
        return new vx_resp_sessiongroup_add_session_t(vx_message_base_t2vx_resp_sessiongroup_add_session_t, false);
    }

    public static vx_resp_sessiongroup_control_audio_injection_t vx_message_base_t2vx_resp_sessiongroup_control_audio_injection_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_sessiongroup_control_audio_injection_t = VxClientProxyJNI.vx_message_base_t2vx_resp_sessiongroup_control_audio_injection_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_sessiongroup_control_audio_injection_t == 0) {
            return null;
        }
        return new vx_resp_sessiongroup_control_audio_injection_t(vx_message_base_t2vx_resp_sessiongroup_control_audio_injection_t, false);
    }

    public static vx_resp_sessiongroup_control_playback_t vx_message_base_t2vx_resp_sessiongroup_control_playback_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_sessiongroup_control_playback_t = VxClientProxyJNI.vx_message_base_t2vx_resp_sessiongroup_control_playback_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_sessiongroup_control_playback_t == 0) {
            return null;
        }
        return new vx_resp_sessiongroup_control_playback_t(vx_message_base_t2vx_resp_sessiongroup_control_playback_t, false);
    }

    public static vx_resp_sessiongroup_control_recording_t vx_message_base_t2vx_resp_sessiongroup_control_recording_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_sessiongroup_control_recording_t = VxClientProxyJNI.vx_message_base_t2vx_resp_sessiongroup_control_recording_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_sessiongroup_control_recording_t == 0) {
            return null;
        }
        return new vx_resp_sessiongroup_control_recording_t(vx_message_base_t2vx_resp_sessiongroup_control_recording_t, false);
    }

    public static vx_resp_sessiongroup_create_t vx_message_base_t2vx_resp_sessiongroup_create_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_sessiongroup_create_t = VxClientProxyJNI.vx_message_base_t2vx_resp_sessiongroup_create_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_sessiongroup_create_t == 0) {
            return null;
        }
        return new vx_resp_sessiongroup_create_t(vx_message_base_t2vx_resp_sessiongroup_create_t, false);
    }

    public static vx_resp_sessiongroup_get_stats_t vx_message_base_t2vx_resp_sessiongroup_get_stats_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_sessiongroup_get_stats_t = VxClientProxyJNI.vx_message_base_t2vx_resp_sessiongroup_get_stats_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_sessiongroup_get_stats_t == 0) {
            return null;
        }
        return new vx_resp_sessiongroup_get_stats_t(vx_message_base_t2vx_resp_sessiongroup_get_stats_t, false);
    }

    public static vx_resp_sessiongroup_remove_session_t vx_message_base_t2vx_resp_sessiongroup_remove_session_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_sessiongroup_remove_session_t = VxClientProxyJNI.vx_message_base_t2vx_resp_sessiongroup_remove_session_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_sessiongroup_remove_session_t == 0) {
            return null;
        }
        return new vx_resp_sessiongroup_remove_session_t(vx_message_base_t2vx_resp_sessiongroup_remove_session_t, false);
    }

    public static vx_resp_sessiongroup_reset_focus_t vx_message_base_t2vx_resp_sessiongroup_reset_focus_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_sessiongroup_reset_focus_t = VxClientProxyJNI.vx_message_base_t2vx_resp_sessiongroup_reset_focus_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_sessiongroup_reset_focus_t == 0) {
            return null;
        }
        return new vx_resp_sessiongroup_reset_focus_t(vx_message_base_t2vx_resp_sessiongroup_reset_focus_t, false);
    }

    public static vx_resp_sessiongroup_set_focus_t vx_message_base_t2vx_resp_sessiongroup_set_focus_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_sessiongroup_set_focus_t = VxClientProxyJNI.vx_message_base_t2vx_resp_sessiongroup_set_focus_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_sessiongroup_set_focus_t == 0) {
            return null;
        }
        return new vx_resp_sessiongroup_set_focus_t(vx_message_base_t2vx_resp_sessiongroup_set_focus_t, false);
    }

    public static vx_resp_sessiongroup_set_playback_options_t vx_message_base_t2vx_resp_sessiongroup_set_playback_options_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_sessiongroup_set_playback_options_t = VxClientProxyJNI.vx_message_base_t2vx_resp_sessiongroup_set_playback_options_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_sessiongroup_set_playback_options_t == 0) {
            return null;
        }
        return new vx_resp_sessiongroup_set_playback_options_t(vx_message_base_t2vx_resp_sessiongroup_set_playback_options_t, false);
    }

    public static vx_resp_sessiongroup_set_session_3d_position_t vx_message_base_t2vx_resp_sessiongroup_set_session_3d_position_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_sessiongroup_set_session_3d_position_t = VxClientProxyJNI.vx_message_base_t2vx_resp_sessiongroup_set_session_3d_position_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_sessiongroup_set_session_3d_position_t == 0) {
            return null;
        }
        return new vx_resp_sessiongroup_set_session_3d_position_t(vx_message_base_t2vx_resp_sessiongroup_set_session_3d_position_t, false);
    }

    public static vx_resp_sessiongroup_set_tx_all_sessions_t vx_message_base_t2vx_resp_sessiongroup_set_tx_all_sessions_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_sessiongroup_set_tx_all_sessions_t = VxClientProxyJNI.vx_message_base_t2vx_resp_sessiongroup_set_tx_all_sessions_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_sessiongroup_set_tx_all_sessions_t == 0) {
            return null;
        }
        return new vx_resp_sessiongroup_set_tx_all_sessions_t(vx_message_base_t2vx_resp_sessiongroup_set_tx_all_sessions_t, false);
    }

    public static vx_resp_sessiongroup_set_tx_no_session_t vx_message_base_t2vx_resp_sessiongroup_set_tx_no_session_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_sessiongroup_set_tx_no_session_t = VxClientProxyJNI.vx_message_base_t2vx_resp_sessiongroup_set_tx_no_session_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_sessiongroup_set_tx_no_session_t == 0) {
            return null;
        }
        return new vx_resp_sessiongroup_set_tx_no_session_t(vx_message_base_t2vx_resp_sessiongroup_set_tx_no_session_t, false);
    }

    public static vx_resp_sessiongroup_set_tx_session_t vx_message_base_t2vx_resp_sessiongroup_set_tx_session_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_sessiongroup_set_tx_session_t = VxClientProxyJNI.vx_message_base_t2vx_resp_sessiongroup_set_tx_session_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_sessiongroup_set_tx_session_t == 0) {
            return null;
        }
        return new vx_resp_sessiongroup_set_tx_session_t(vx_message_base_t2vx_resp_sessiongroup_set_tx_session_t, false);
    }

    public static vx_resp_sessiongroup_terminate_t vx_message_base_t2vx_resp_sessiongroup_terminate_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_sessiongroup_terminate_t = VxClientProxyJNI.vx_message_base_t2vx_resp_sessiongroup_terminate_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_sessiongroup_terminate_t == 0) {
            return null;
        }
        return new vx_resp_sessiongroup_terminate_t(vx_message_base_t2vx_resp_sessiongroup_terminate_t, false);
    }

    public static vx_resp_sessiongroup_unset_focus_t vx_message_base_t2vx_resp_sessiongroup_unset_focus_t(vx_message_base_t com_vivox_service_vx_message_base_t) {
        long vx_message_base_t2vx_resp_sessiongroup_unset_focus_t = VxClientProxyJNI.vx_message_base_t2vx_resp_sessiongroup_unset_focus_t(vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
        if (vx_message_base_t2vx_resp_sessiongroup_unset_focus_t == 0) {
            return null;
        }
        return new vx_resp_sessiongroup_unset_focus_t(vx_message_base_t2vx_resp_sessiongroup_unset_focus_t, false);
    }

    public static void vx_name_value_pair_create(SWIGTYPE_p_p_vx_name_value_pair sWIGTYPE_p_p_vx_name_value_pair) {
        VxClientProxyJNI.vx_name_value_pair_create(SWIGTYPE_p_p_vx_name_value_pair.getCPtr(sWIGTYPE_p_p_vx_name_value_pair));
    }

    public static void vx_name_value_pair_free(vx_name_value_pair_t com_vivox_service_vx_name_value_pair_t) {
        VxClientProxyJNI.vx_name_value_pair_free(vx_name_value_pair_t.getCPtr(com_vivox_service_vx_name_value_pair_t), com_vivox_service_vx_name_value_pair_t);
    }

    public static void vx_name_value_pairs_create(int i, SWIGTYPE_p_p_p_vx_name_value_pair sWIGTYPE_p_p_p_vx_name_value_pair) {
        VxClientProxyJNI.vx_name_value_pairs_create(i, SWIGTYPE_p_p_p_vx_name_value_pair.getCPtr(sWIGTYPE_p_p_p_vx_name_value_pair));
    }

    public static void vx_name_value_pairs_free(SWIGTYPE_p_p_vx_name_value_pair sWIGTYPE_p_p_vx_name_value_pair, int i) {
        VxClientProxyJNI.vx_name_value_pairs_free(SWIGTYPE_p_p_vx_name_value_pair.getCPtr(sWIGTYPE_p_p_vx_name_value_pair), i);
    }

    public static vx_name_value_pair_t vx_name_value_pairs_t_get_list_item(SWIGTYPE_p_p_vx_name_value_pair sWIGTYPE_p_p_vx_name_value_pair, int i) {
        long vx_name_value_pairs_t_get_list_item = VxClientProxyJNI.vx_name_value_pairs_t_get_list_item(SWIGTYPE_p_p_vx_name_value_pair.getCPtr(sWIGTYPE_p_p_vx_name_value_pair), i);
        if (vx_name_value_pairs_t_get_list_item == 0) {
            return null;
        }
        return new vx_name_value_pair_t(vx_name_value_pairs_t_get_list_item, false);
    }

    public static void vx_name_value_pairs_t_set_list_item(SWIGTYPE_p_p_vx_name_value_pair sWIGTYPE_p_p_vx_name_value_pair, int i, vx_name_value_pair_t com_vivox_service_vx_name_value_pair_t) {
        VxClientProxyJNI.vx_name_value_pairs_t_set_list_item(SWIGTYPE_p_p_vx_name_value_pair.getCPtr(sWIGTYPE_p_p_vx_name_value_pair), i, vx_name_value_pair_t.getCPtr(com_vivox_service_vx_name_value_pair_t), com_vivox_service_vx_name_value_pair_t);
    }

    public static void vx_on_application_exit() {
        VxClientProxyJNI.vx_on_application_exit();
    }

    public static void vx_participant_create(SWIGTYPE_p_p_vx_participant sWIGTYPE_p_p_vx_participant) {
        VxClientProxyJNI.vx_participant_create(SWIGTYPE_p_p_vx_participant.getCPtr(sWIGTYPE_p_p_vx_participant));
    }

    public static void vx_participant_free(vx_participant_t com_vivox_service_vx_participant_t) {
        VxClientProxyJNI.vx_participant_free(vx_participant_t.getCPtr(com_vivox_service_vx_participant_t), com_vivox_service_vx_participant_t);
    }

    public static void vx_participant_list_create(int i, SWIGTYPE_p_p_p_vx_participant sWIGTYPE_p_p_p_vx_participant) {
        VxClientProxyJNI.vx_participant_list_create(i, SWIGTYPE_p_p_p_vx_participant.getCPtr(sWIGTYPE_p_p_p_vx_participant));
    }

    public static void vx_participant_list_free(SWIGTYPE_p_p_vx_participant sWIGTYPE_p_p_vx_participant, int i) {
        VxClientProxyJNI.vx_participant_list_free(SWIGTYPE_p_p_vx_participant.getCPtr(sWIGTYPE_p_p_vx_participant), i);
    }

    public static String vx_read_crash_dump(int i) {
        return VxClientProxyJNI.vx_read_crash_dump(i);
    }

    public static void vx_recording_frame_create(SWIGTYPE_p_p_vx_recording_frame sWIGTYPE_p_p_vx_recording_frame) {
        VxClientProxyJNI.vx_recording_frame_create(SWIGTYPE_p_p_vx_recording_frame.getCPtr(sWIGTYPE_p_p_vx_recording_frame));
    }

    public static void vx_recording_frame_free(vx_recording_frame_t com_vivox_service_vx_recording_frame_t) {
        VxClientProxyJNI.vx_recording_frame_free(vx_recording_frame_t.getCPtr(com_vivox_service_vx_recording_frame_t), com_vivox_service_vx_recording_frame_t);
    }

    public static void vx_recording_frame_list_create(int i, SWIGTYPE_p_p_p_vx_recording_frame sWIGTYPE_p_p_p_vx_recording_frame) {
        VxClientProxyJNI.vx_recording_frame_list_create(i, SWIGTYPE_p_p_p_vx_recording_frame.getCPtr(sWIGTYPE_p_p_p_vx_recording_frame));
    }

    public static void vx_recording_frame_list_free(SWIGTYPE_p_p_vx_recording_frame sWIGTYPE_p_p_vx_recording_frame, int i) {
        VxClientProxyJNI.vx_recording_frame_list_free(SWIGTYPE_p_p_vx_recording_frame.getCPtr(sWIGTYPE_p_p_vx_recording_frame), i);
    }

    public static void vx_register_logging_initialization(vx_log_type com_vivox_service_vx_log_type, String str, String str2, String str3, int i, SWIGTYPE_p_f_p_q_const__char_p_q_const__char_p_q_const__char__void sWIGTYPE_p_f_p_q_const__char_p_q_const__char_p_q_const__char__void) {
        VxClientProxyJNI.vx_register_logging_initialization(com_vivox_service_vx_log_type.swigValue(), str, str2, str3, i, SWIGTYPE_p_f_p_q_const__char_p_q_const__char_p_q_const__char__void.getCPtr(sWIGTYPE_p_f_p_q_const__char_p_q_const__char_p_q_const__char__void));
    }

    public static void vx_register_message_notification_handler(SWIGTYPE_p_f_p_void__void sWIGTYPE_p_f_p_void__void, SWIGTYPE_p_void sWIGTYPE_p_void) {
        VxClientProxyJNI.vx_register_message_notification_handler(SWIGTYPE_p_f_p_void__void.getCPtr(sWIGTYPE_p_f_p_void__void), SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void));
    }

    public static void vx_req_account_anonymous_login_create(SWIGTYPE_p_p_vx_req_account_anonymous_login sWIGTYPE_p_p_vx_req_account_anonymous_login) {
        VxClientProxyJNI.vx_req_account_anonymous_login_create(SWIGTYPE_p_p_vx_req_account_anonymous_login.getCPtr(sWIGTYPE_p_p_vx_req_account_anonymous_login));
    }

    public static void vx_req_account_authtoken_login_create(SWIGTYPE_p_p_vx_req_account_authtoken_login sWIGTYPE_p_p_vx_req_account_authtoken_login) {
        VxClientProxyJNI.vx_req_account_authtoken_login_create(SWIGTYPE_p_p_vx_req_account_authtoken_login.getCPtr(sWIGTYPE_p_p_vx_req_account_authtoken_login));
    }

    public static void vx_req_account_buddy_delete_create(SWIGTYPE_p_p_vx_req_account_buddy_delete sWIGTYPE_p_p_vx_req_account_buddy_delete) {
        VxClientProxyJNI.vx_req_account_buddy_delete_create(SWIGTYPE_p_p_vx_req_account_buddy_delete.getCPtr(sWIGTYPE_p_p_vx_req_account_buddy_delete));
    }

    public static void vx_req_account_buddy_search_create(SWIGTYPE_p_p_vx_req_account_buddy_search sWIGTYPE_p_p_vx_req_account_buddy_search) {
        VxClientProxyJNI.vx_req_account_buddy_search_create(SWIGTYPE_p_p_vx_req_account_buddy_search.getCPtr(sWIGTYPE_p_p_vx_req_account_buddy_search));
    }

    public static void vx_req_account_buddy_set_create(SWIGTYPE_p_p_vx_req_account_buddy_set sWIGTYPE_p_p_vx_req_account_buddy_set) {
        VxClientProxyJNI.vx_req_account_buddy_set_create(SWIGTYPE_p_p_vx_req_account_buddy_set.getCPtr(sWIGTYPE_p_p_vx_req_account_buddy_set));
    }

    public static void vx_req_account_buddygroup_delete_create(SWIGTYPE_p_p_vx_req_account_buddygroup_delete sWIGTYPE_p_p_vx_req_account_buddygroup_delete) {
        VxClientProxyJNI.vx_req_account_buddygroup_delete_create(SWIGTYPE_p_p_vx_req_account_buddygroup_delete.getCPtr(sWIGTYPE_p_p_vx_req_account_buddygroup_delete));
    }

    public static void vx_req_account_buddygroup_set_create(SWIGTYPE_p_p_vx_req_account_buddygroup_set sWIGTYPE_p_p_vx_req_account_buddygroup_set) {
        VxClientProxyJNI.vx_req_account_buddygroup_set_create(SWIGTYPE_p_p_vx_req_account_buddygroup_set.getCPtr(sWIGTYPE_p_p_vx_req_account_buddygroup_set));
    }

    public static void vx_req_account_channel_add_acl_create(SWIGTYPE_p_p_vx_req_account_channel_add_acl sWIGTYPE_p_p_vx_req_account_channel_add_acl) {
        VxClientProxyJNI.vx_req_account_channel_add_acl_create(SWIGTYPE_p_p_vx_req_account_channel_add_acl.getCPtr(sWIGTYPE_p_p_vx_req_account_channel_add_acl));
    }

    public static void vx_req_account_channel_add_moderator_create(SWIGTYPE_p_p_vx_req_account_channel_add_moderator sWIGTYPE_p_p_vx_req_account_channel_add_moderator) {
        VxClientProxyJNI.vx_req_account_channel_add_moderator_create(SWIGTYPE_p_p_vx_req_account_channel_add_moderator.getCPtr(sWIGTYPE_p_p_vx_req_account_channel_add_moderator));
    }

    public static void vx_req_account_channel_change_owner_create(SWIGTYPE_p_p_vx_req_account_channel_change_owner sWIGTYPE_p_p_vx_req_account_channel_change_owner) {
        VxClientProxyJNI.vx_req_account_channel_change_owner_create(SWIGTYPE_p_p_vx_req_account_channel_change_owner.getCPtr(sWIGTYPE_p_p_vx_req_account_channel_change_owner));
    }

    public static void vx_req_account_channel_create_create(SWIGTYPE_p_p_vx_req_account_channel_create sWIGTYPE_p_p_vx_req_account_channel_create) {
        VxClientProxyJNI.vx_req_account_channel_create_create(SWIGTYPE_p_p_vx_req_account_channel_create.getCPtr(sWIGTYPE_p_p_vx_req_account_channel_create));
    }

    public static void vx_req_account_channel_delete_create(SWIGTYPE_p_p_vx_req_account_channel_delete sWIGTYPE_p_p_vx_req_account_channel_delete) {
        VxClientProxyJNI.vx_req_account_channel_delete_create(SWIGTYPE_p_p_vx_req_account_channel_delete.getCPtr(sWIGTYPE_p_p_vx_req_account_channel_delete));
    }

    public static void vx_req_account_channel_favorite_delete_create(SWIGTYPE_p_p_vx_req_account_channel_favorite_delete sWIGTYPE_p_p_vx_req_account_channel_favorite_delete) {
        VxClientProxyJNI.vx_req_account_channel_favorite_delete_create(SWIGTYPE_p_p_vx_req_account_channel_favorite_delete.getCPtr(sWIGTYPE_p_p_vx_req_account_channel_favorite_delete));
    }

    public static void vx_req_account_channel_favorite_group_delete_create(SWIGTYPE_p_p_vx_req_account_channel_favorite_group_delete sWIGTYPE_p_p_vx_req_account_channel_favorite_group_delete) {
        VxClientProxyJNI.vx_req_account_channel_favorite_group_delete_create(SWIGTYPE_p_p_vx_req_account_channel_favorite_group_delete.getCPtr(sWIGTYPE_p_p_vx_req_account_channel_favorite_group_delete));
    }

    public static void vx_req_account_channel_favorite_group_set_create(SWIGTYPE_p_p_vx_req_account_channel_favorite_group_set sWIGTYPE_p_p_vx_req_account_channel_favorite_group_set) {
        VxClientProxyJNI.vx_req_account_channel_favorite_group_set_create(SWIGTYPE_p_p_vx_req_account_channel_favorite_group_set.getCPtr(sWIGTYPE_p_p_vx_req_account_channel_favorite_group_set));
    }

    public static void vx_req_account_channel_favorite_set_create(SWIGTYPE_p_p_vx_req_account_channel_favorite_set sWIGTYPE_p_p_vx_req_account_channel_favorite_set) {
        VxClientProxyJNI.vx_req_account_channel_favorite_set_create(SWIGTYPE_p_p_vx_req_account_channel_favorite_set.getCPtr(sWIGTYPE_p_p_vx_req_account_channel_favorite_set));
    }

    public static void vx_req_account_channel_favorites_get_list_create(SWIGTYPE_p_p_vx_req_account_channel_favorites_get_list sWIGTYPE_p_p_vx_req_account_channel_favorites_get_list) {
        VxClientProxyJNI.vx_req_account_channel_favorites_get_list_create(SWIGTYPE_p_p_vx_req_account_channel_favorites_get_list.getCPtr(sWIGTYPE_p_p_vx_req_account_channel_favorites_get_list));
    }

    public static void vx_req_account_channel_get_acl_create(SWIGTYPE_p_p_vx_req_account_channel_get_acl sWIGTYPE_p_p_vx_req_account_channel_get_acl) {
        VxClientProxyJNI.vx_req_account_channel_get_acl_create(SWIGTYPE_p_p_vx_req_account_channel_get_acl.getCPtr(sWIGTYPE_p_p_vx_req_account_channel_get_acl));
    }

    public static void vx_req_account_channel_get_info_create(SWIGTYPE_p_p_vx_req_account_channel_get_info sWIGTYPE_p_p_vx_req_account_channel_get_info) {
        VxClientProxyJNI.vx_req_account_channel_get_info_create(SWIGTYPE_p_p_vx_req_account_channel_get_info.getCPtr(sWIGTYPE_p_p_vx_req_account_channel_get_info));
    }

    public static void vx_req_account_channel_get_moderators_create(SWIGTYPE_p_p_vx_req_account_channel_get_moderators sWIGTYPE_p_p_vx_req_account_channel_get_moderators) {
        VxClientProxyJNI.vx_req_account_channel_get_moderators_create(SWIGTYPE_p_p_vx_req_account_channel_get_moderators.getCPtr(sWIGTYPE_p_p_vx_req_account_channel_get_moderators));
    }

    public static void vx_req_account_channel_get_participants_create(SWIGTYPE_p_p_vx_req_account_channel_get_participants sWIGTYPE_p_p_vx_req_account_channel_get_participants) {
        VxClientProxyJNI.vx_req_account_channel_get_participants_create(SWIGTYPE_p_p_vx_req_account_channel_get_participants.getCPtr(sWIGTYPE_p_p_vx_req_account_channel_get_participants));
    }

    public static void vx_req_account_channel_remove_acl_create(SWIGTYPE_p_p_vx_req_account_channel_remove_acl sWIGTYPE_p_p_vx_req_account_channel_remove_acl) {
        VxClientProxyJNI.vx_req_account_channel_remove_acl_create(SWIGTYPE_p_p_vx_req_account_channel_remove_acl.getCPtr(sWIGTYPE_p_p_vx_req_account_channel_remove_acl));
    }

    public static void vx_req_account_channel_remove_moderator_create(SWIGTYPE_p_p_vx_req_account_channel_remove_moderator sWIGTYPE_p_p_vx_req_account_channel_remove_moderator) {
        VxClientProxyJNI.vx_req_account_channel_remove_moderator_create(SWIGTYPE_p_p_vx_req_account_channel_remove_moderator.getCPtr(sWIGTYPE_p_p_vx_req_account_channel_remove_moderator));
    }

    public static void vx_req_account_channel_search_create(SWIGTYPE_p_p_vx_req_account_channel_search sWIGTYPE_p_p_vx_req_account_channel_search) {
        VxClientProxyJNI.vx_req_account_channel_search_create(SWIGTYPE_p_p_vx_req_account_channel_search.getCPtr(sWIGTYPE_p_p_vx_req_account_channel_search));
    }

    public static void vx_req_account_channel_update_create(SWIGTYPE_p_p_vx_req_account_channel_update sWIGTYPE_p_p_vx_req_account_channel_update) {
        VxClientProxyJNI.vx_req_account_channel_update_create(SWIGTYPE_p_p_vx_req_account_channel_update.getCPtr(sWIGTYPE_p_p_vx_req_account_channel_update));
    }

    public static void vx_req_account_create_auto_accept_rule_create(SWIGTYPE_p_p_vx_req_account_create_auto_accept_rule sWIGTYPE_p_p_vx_req_account_create_auto_accept_rule) {
        VxClientProxyJNI.vx_req_account_create_auto_accept_rule_create(SWIGTYPE_p_p_vx_req_account_create_auto_accept_rule.getCPtr(sWIGTYPE_p_p_vx_req_account_create_auto_accept_rule));
    }

    public static void vx_req_account_create_block_rule_create(SWIGTYPE_p_p_vx_req_account_create_block_rule sWIGTYPE_p_p_vx_req_account_create_block_rule) {
        VxClientProxyJNI.vx_req_account_create_block_rule_create(SWIGTYPE_p_p_vx_req_account_create_block_rule.getCPtr(sWIGTYPE_p_p_vx_req_account_create_block_rule));
    }

    public static void vx_req_account_delete_auto_accept_rule_create(SWIGTYPE_p_p_vx_req_account_delete_auto_accept_rule sWIGTYPE_p_p_vx_req_account_delete_auto_accept_rule) {
        VxClientProxyJNI.vx_req_account_delete_auto_accept_rule_create(SWIGTYPE_p_p_vx_req_account_delete_auto_accept_rule.getCPtr(sWIGTYPE_p_p_vx_req_account_delete_auto_accept_rule));
    }

    public static void vx_req_account_delete_block_rule_create(SWIGTYPE_p_p_vx_req_account_delete_block_rule sWIGTYPE_p_p_vx_req_account_delete_block_rule) {
        VxClientProxyJNI.vx_req_account_delete_block_rule_create(SWIGTYPE_p_p_vx_req_account_delete_block_rule.getCPtr(sWIGTYPE_p_p_vx_req_account_delete_block_rule));
    }

    public static void vx_req_account_get_account_create(SWIGTYPE_p_p_vx_req_account_get_account sWIGTYPE_p_p_vx_req_account_get_account) {
        VxClientProxyJNI.vx_req_account_get_account_create(SWIGTYPE_p_p_vx_req_account_get_account.getCPtr(sWIGTYPE_p_p_vx_req_account_get_account));
    }

    public static void vx_req_account_get_session_fonts_create(SWIGTYPE_p_p_vx_req_account_get_session_fonts sWIGTYPE_p_p_vx_req_account_get_session_fonts) {
        VxClientProxyJNI.vx_req_account_get_session_fonts_create(SWIGTYPE_p_p_vx_req_account_get_session_fonts.getCPtr(sWIGTYPE_p_p_vx_req_account_get_session_fonts));
    }

    public static void vx_req_account_get_template_fonts_create(SWIGTYPE_p_p_vx_req_account_get_template_fonts sWIGTYPE_p_p_vx_req_account_get_template_fonts) {
        VxClientProxyJNI.vx_req_account_get_template_fonts_create(SWIGTYPE_p_p_vx_req_account_get_template_fonts.getCPtr(sWIGTYPE_p_p_vx_req_account_get_template_fonts));
    }

    public static void vx_req_account_list_auto_accept_rules_create(SWIGTYPE_p_p_vx_req_account_list_auto_accept_rules sWIGTYPE_p_p_vx_req_account_list_auto_accept_rules) {
        VxClientProxyJNI.vx_req_account_list_auto_accept_rules_create(SWIGTYPE_p_p_vx_req_account_list_auto_accept_rules.getCPtr(sWIGTYPE_p_p_vx_req_account_list_auto_accept_rules));
    }

    public static void vx_req_account_list_block_rules_create(SWIGTYPE_p_p_vx_req_account_list_block_rules sWIGTYPE_p_p_vx_req_account_list_block_rules) {
        VxClientProxyJNI.vx_req_account_list_block_rules_create(SWIGTYPE_p_p_vx_req_account_list_block_rules.getCPtr(sWIGTYPE_p_p_vx_req_account_list_block_rules));
    }

    public static void vx_req_account_list_buddies_and_groups_create(SWIGTYPE_p_p_vx_req_account_list_buddies_and_groups sWIGTYPE_p_p_vx_req_account_list_buddies_and_groups) {
        VxClientProxyJNI.vx_req_account_list_buddies_and_groups_create(SWIGTYPE_p_p_vx_req_account_list_buddies_and_groups.getCPtr(sWIGTYPE_p_p_vx_req_account_list_buddies_and_groups));
    }

    public static void vx_req_account_login_create(SWIGTYPE_p_p_vx_req_account_login sWIGTYPE_p_p_vx_req_account_login) {
        VxClientProxyJNI.vx_req_account_login_create(SWIGTYPE_p_p_vx_req_account_login.getCPtr(sWIGTYPE_p_p_vx_req_account_login));
    }

    public static void vx_req_account_logout_create(SWIGTYPE_p_p_vx_req_account_logout sWIGTYPE_p_p_vx_req_account_logout) {
        VxClientProxyJNI.vx_req_account_logout_create(SWIGTYPE_p_p_vx_req_account_logout.getCPtr(sWIGTYPE_p_p_vx_req_account_logout));
    }

    public static void vx_req_account_post_crash_dump_create(SWIGTYPE_p_p_vx_req_account_post_crash_dump sWIGTYPE_p_p_vx_req_account_post_crash_dump) {
        VxClientProxyJNI.vx_req_account_post_crash_dump_create(SWIGTYPE_p_p_vx_req_account_post_crash_dump.getCPtr(sWIGTYPE_p_p_vx_req_account_post_crash_dump));
    }

    public static void vx_req_account_send_message_create(SWIGTYPE_p_p_vx_req_account_send_message sWIGTYPE_p_p_vx_req_account_send_message) {
        VxClientProxyJNI.vx_req_account_send_message_create(SWIGTYPE_p_p_vx_req_account_send_message.getCPtr(sWIGTYPE_p_p_vx_req_account_send_message));
    }

    public static void vx_req_account_send_sms_create(SWIGTYPE_p_p_vx_req_account_send_sms sWIGTYPE_p_p_vx_req_account_send_sms) {
        VxClientProxyJNI.vx_req_account_send_sms_create(SWIGTYPE_p_p_vx_req_account_send_sms.getCPtr(sWIGTYPE_p_p_vx_req_account_send_sms));
    }

    public static void vx_req_account_send_subscription_reply_create(SWIGTYPE_p_p_vx_req_account_send_subscription_reply sWIGTYPE_p_p_vx_req_account_send_subscription_reply) {
        VxClientProxyJNI.vx_req_account_send_subscription_reply_create(SWIGTYPE_p_p_vx_req_account_send_subscription_reply.getCPtr(sWIGTYPE_p_p_vx_req_account_send_subscription_reply));
    }

    public static void vx_req_account_send_user_app_data_create(SWIGTYPE_p_p_vx_req_account_send_user_app_data sWIGTYPE_p_p_vx_req_account_send_user_app_data) {
        VxClientProxyJNI.vx_req_account_send_user_app_data_create(SWIGTYPE_p_p_vx_req_account_send_user_app_data.getCPtr(sWIGTYPE_p_p_vx_req_account_send_user_app_data));
    }

    public static void vx_req_account_set_login_properties_create(SWIGTYPE_p_p_vx_req_account_set_login_properties sWIGTYPE_p_p_vx_req_account_set_login_properties) {
        VxClientProxyJNI.vx_req_account_set_login_properties_create(SWIGTYPE_p_p_vx_req_account_set_login_properties.getCPtr(sWIGTYPE_p_p_vx_req_account_set_login_properties));
    }

    public static void vx_req_account_set_presence_create(SWIGTYPE_p_p_vx_req_account_set_presence sWIGTYPE_p_p_vx_req_account_set_presence) {
        VxClientProxyJNI.vx_req_account_set_presence_create(SWIGTYPE_p_p_vx_req_account_set_presence.getCPtr(sWIGTYPE_p_p_vx_req_account_set_presence));
    }

    public static void vx_req_account_update_account_create(SWIGTYPE_p_p_vx_req_account_update_account sWIGTYPE_p_p_vx_req_account_update_account) {
        VxClientProxyJNI.vx_req_account_update_account_create(SWIGTYPE_p_p_vx_req_account_update_account.getCPtr(sWIGTYPE_p_p_vx_req_account_update_account));
    }

    public static void vx_req_account_web_call_create(SWIGTYPE_p_p_vx_req_account_web_call sWIGTYPE_p_p_vx_req_account_web_call) {
        VxClientProxyJNI.vx_req_account_web_call_create(SWIGTYPE_p_p_vx_req_account_web_call.getCPtr(sWIGTYPE_p_p_vx_req_account_web_call));
    }

    public static void vx_req_aux_capture_audio_start_create(SWIGTYPE_p_p_vx_req_aux_capture_audio_start sWIGTYPE_p_p_vx_req_aux_capture_audio_start) {
        VxClientProxyJNI.vx_req_aux_capture_audio_start_create(SWIGTYPE_p_p_vx_req_aux_capture_audio_start.getCPtr(sWIGTYPE_p_p_vx_req_aux_capture_audio_start));
    }

    public static void vx_req_aux_capture_audio_stop_create(SWIGTYPE_p_p_vx_req_aux_capture_audio_stop sWIGTYPE_p_p_vx_req_aux_capture_audio_stop) {
        VxClientProxyJNI.vx_req_aux_capture_audio_stop_create(SWIGTYPE_p_p_vx_req_aux_capture_audio_stop.getCPtr(sWIGTYPE_p_p_vx_req_aux_capture_audio_stop));
    }

    public static void vx_req_aux_connectivity_info_create(SWIGTYPE_p_p_vx_req_aux_connectivity_info sWIGTYPE_p_p_vx_req_aux_connectivity_info) {
        VxClientProxyJNI.vx_req_aux_connectivity_info_create(SWIGTYPE_p_p_vx_req_aux_connectivity_info.getCPtr(sWIGTYPE_p_p_vx_req_aux_connectivity_info));
    }

    public static void vx_req_aux_create_account_create(SWIGTYPE_p_p_vx_req_aux_create_account sWIGTYPE_p_p_vx_req_aux_create_account) {
        VxClientProxyJNI.vx_req_aux_create_account_create(SWIGTYPE_p_p_vx_req_aux_create_account.getCPtr(sWIGTYPE_p_p_vx_req_aux_create_account));
    }

    public static void vx_req_aux_deactivate_account_create(SWIGTYPE_p_p_vx_req_aux_deactivate_account sWIGTYPE_p_p_vx_req_aux_deactivate_account) {
        VxClientProxyJNI.vx_req_aux_deactivate_account_create(SWIGTYPE_p_p_vx_req_aux_deactivate_account.getCPtr(sWIGTYPE_p_p_vx_req_aux_deactivate_account));
    }

    public static void vx_req_aux_diagnostic_state_dump_create(SWIGTYPE_p_p_vx_req_aux_diagnostic_state_dump sWIGTYPE_p_p_vx_req_aux_diagnostic_state_dump) {
        VxClientProxyJNI.vx_req_aux_diagnostic_state_dump_create(SWIGTYPE_p_p_vx_req_aux_diagnostic_state_dump.getCPtr(sWIGTYPE_p_p_vx_req_aux_diagnostic_state_dump));
    }

    public static void vx_req_aux_get_capture_devices_create(SWIGTYPE_p_p_vx_req_aux_get_capture_devices sWIGTYPE_p_p_vx_req_aux_get_capture_devices) {
        VxClientProxyJNI.vx_req_aux_get_capture_devices_create(SWIGTYPE_p_p_vx_req_aux_get_capture_devices.getCPtr(sWIGTYPE_p_p_vx_req_aux_get_capture_devices));
    }

    public static void vx_req_aux_get_mic_level_create(SWIGTYPE_p_p_vx_req_aux_get_mic_level sWIGTYPE_p_p_vx_req_aux_get_mic_level) {
        VxClientProxyJNI.vx_req_aux_get_mic_level_create(SWIGTYPE_p_p_vx_req_aux_get_mic_level.getCPtr(sWIGTYPE_p_p_vx_req_aux_get_mic_level));
    }

    public static void vx_req_aux_get_render_devices_create(SWIGTYPE_p_p_vx_req_aux_get_render_devices sWIGTYPE_p_p_vx_req_aux_get_render_devices) {
        VxClientProxyJNI.vx_req_aux_get_render_devices_create(SWIGTYPE_p_p_vx_req_aux_get_render_devices.getCPtr(sWIGTYPE_p_p_vx_req_aux_get_render_devices));
    }

    public static void vx_req_aux_get_speaker_level_create(SWIGTYPE_p_p_vx_req_aux_get_speaker_level sWIGTYPE_p_p_vx_req_aux_get_speaker_level) {
        VxClientProxyJNI.vx_req_aux_get_speaker_level_create(SWIGTYPE_p_p_vx_req_aux_get_speaker_level.getCPtr(sWIGTYPE_p_p_vx_req_aux_get_speaker_level));
    }

    public static void vx_req_aux_get_vad_properties_create(SWIGTYPE_p_p_vx_req_aux_get_vad_properties sWIGTYPE_p_p_vx_req_aux_get_vad_properties) {
        VxClientProxyJNI.vx_req_aux_get_vad_properties_create(SWIGTYPE_p_p_vx_req_aux_get_vad_properties.getCPtr(sWIGTYPE_p_p_vx_req_aux_get_vad_properties));
    }

    public static void vx_req_aux_global_monitor_keyboard_mouse_create(SWIGTYPE_p_p_vx_req_aux_global_monitor_keyboard_mouse sWIGTYPE_p_p_vx_req_aux_global_monitor_keyboard_mouse) {
        VxClientProxyJNI.vx_req_aux_global_monitor_keyboard_mouse_create(SWIGTYPE_p_p_vx_req_aux_global_monitor_keyboard_mouse.getCPtr(sWIGTYPE_p_p_vx_req_aux_global_monitor_keyboard_mouse));
    }

    public static void vx_req_aux_global_monitor_keyboard_mouse_t_set_codes_item(vx_req_aux_global_monitor_keyboard_mouse_t com_vivox_service_vx_req_aux_global_monitor_keyboard_mouse_t, int i, int i2) {
        VxClientProxyJNI.vx_req_aux_global_monitor_keyboard_mouse_t_set_codes_item(vx_req_aux_global_monitor_keyboard_mouse_t.getCPtr(com_vivox_service_vx_req_aux_global_monitor_keyboard_mouse_t), com_vivox_service_vx_req_aux_global_monitor_keyboard_mouse_t, i, i2);
    }

    public static void vx_req_aux_notify_application_state_change_create(SWIGTYPE_p_p_vx_req_aux_notify_application_state_change sWIGTYPE_p_p_vx_req_aux_notify_application_state_change) {
        VxClientProxyJNI.vx_req_aux_notify_application_state_change_create(SWIGTYPE_p_p_vx_req_aux_notify_application_state_change.getCPtr(sWIGTYPE_p_p_vx_req_aux_notify_application_state_change));
    }

    public static void vx_req_aux_play_audio_buffer_create(SWIGTYPE_p_p_vx_req_aux_play_audio_buffer sWIGTYPE_p_p_vx_req_aux_play_audio_buffer) {
        VxClientProxyJNI.vx_req_aux_play_audio_buffer_create(SWIGTYPE_p_p_vx_req_aux_play_audio_buffer.getCPtr(sWIGTYPE_p_p_vx_req_aux_play_audio_buffer));
    }

    public static void vx_req_aux_reactivate_account_create(SWIGTYPE_p_p_vx_req_aux_reactivate_account sWIGTYPE_p_p_vx_req_aux_reactivate_account) {
        VxClientProxyJNI.vx_req_aux_reactivate_account_create(SWIGTYPE_p_p_vx_req_aux_reactivate_account.getCPtr(sWIGTYPE_p_p_vx_req_aux_reactivate_account));
    }

    public static void vx_req_aux_render_audio_modify_create(SWIGTYPE_p_p_vx_req_aux_render_audio_modify sWIGTYPE_p_p_vx_req_aux_render_audio_modify) {
        VxClientProxyJNI.vx_req_aux_render_audio_modify_create(SWIGTYPE_p_p_vx_req_aux_render_audio_modify.getCPtr(sWIGTYPE_p_p_vx_req_aux_render_audio_modify));
    }

    public static void vx_req_aux_render_audio_start_create(SWIGTYPE_p_p_vx_req_aux_render_audio_start sWIGTYPE_p_p_vx_req_aux_render_audio_start) {
        VxClientProxyJNI.vx_req_aux_render_audio_start_create(SWIGTYPE_p_p_vx_req_aux_render_audio_start.getCPtr(sWIGTYPE_p_p_vx_req_aux_render_audio_start));
    }

    public static void vx_req_aux_render_audio_stop_create(SWIGTYPE_p_p_vx_req_aux_render_audio_stop sWIGTYPE_p_p_vx_req_aux_render_audio_stop) {
        VxClientProxyJNI.vx_req_aux_render_audio_stop_create(SWIGTYPE_p_p_vx_req_aux_render_audio_stop.getCPtr(sWIGTYPE_p_p_vx_req_aux_render_audio_stop));
    }

    public static void vx_req_aux_reset_password_create(SWIGTYPE_p_p_vx_req_aux_reset_password sWIGTYPE_p_p_vx_req_aux_reset_password) {
        VxClientProxyJNI.vx_req_aux_reset_password_create(SWIGTYPE_p_p_vx_req_aux_reset_password.getCPtr(sWIGTYPE_p_p_vx_req_aux_reset_password));
    }

    public static void vx_req_aux_set_capture_device_create(SWIGTYPE_p_p_vx_req_aux_set_capture_device sWIGTYPE_p_p_vx_req_aux_set_capture_device) {
        VxClientProxyJNI.vx_req_aux_set_capture_device_create(SWIGTYPE_p_p_vx_req_aux_set_capture_device.getCPtr(sWIGTYPE_p_p_vx_req_aux_set_capture_device));
    }

    public static void vx_req_aux_set_idle_timeout_create(SWIGTYPE_p_p_vx_req_aux_set_idle_timeout sWIGTYPE_p_p_vx_req_aux_set_idle_timeout) {
        VxClientProxyJNI.vx_req_aux_set_idle_timeout_create(SWIGTYPE_p_p_vx_req_aux_set_idle_timeout.getCPtr(sWIGTYPE_p_p_vx_req_aux_set_idle_timeout));
    }

    public static void vx_req_aux_set_mic_level_create(SWIGTYPE_p_p_vx_req_aux_set_mic_level sWIGTYPE_p_p_vx_req_aux_set_mic_level) {
        VxClientProxyJNI.vx_req_aux_set_mic_level_create(SWIGTYPE_p_p_vx_req_aux_set_mic_level.getCPtr(sWIGTYPE_p_p_vx_req_aux_set_mic_level));
    }

    public static void vx_req_aux_set_render_device_create(SWIGTYPE_p_p_vx_req_aux_set_render_device sWIGTYPE_p_p_vx_req_aux_set_render_device) {
        VxClientProxyJNI.vx_req_aux_set_render_device_create(SWIGTYPE_p_p_vx_req_aux_set_render_device.getCPtr(sWIGTYPE_p_p_vx_req_aux_set_render_device));
    }

    public static void vx_req_aux_set_speaker_level_create(SWIGTYPE_p_p_vx_req_aux_set_speaker_level sWIGTYPE_p_p_vx_req_aux_set_speaker_level) {
        VxClientProxyJNI.vx_req_aux_set_speaker_level_create(SWIGTYPE_p_p_vx_req_aux_set_speaker_level.getCPtr(sWIGTYPE_p_p_vx_req_aux_set_speaker_level));
    }

    public static void vx_req_aux_set_vad_properties_create(SWIGTYPE_p_p_vx_req_aux_set_vad_properties sWIGTYPE_p_p_vx_req_aux_set_vad_properties) {
        VxClientProxyJNI.vx_req_aux_set_vad_properties_create(SWIGTYPE_p_p_vx_req_aux_set_vad_properties.getCPtr(sWIGTYPE_p_p_vx_req_aux_set_vad_properties));
    }

    public static void vx_req_aux_start_buffer_capture_create(SWIGTYPE_p_p_vx_req_aux_start_buffer_capture sWIGTYPE_p_p_vx_req_aux_start_buffer_capture) {
        VxClientProxyJNI.vx_req_aux_start_buffer_capture_create(SWIGTYPE_p_p_vx_req_aux_start_buffer_capture.getCPtr(sWIGTYPE_p_p_vx_req_aux_start_buffer_capture));
    }

    public static void vx_req_channel_ban_user_create(SWIGTYPE_p_p_vx_req_channel_ban_user sWIGTYPE_p_p_vx_req_channel_ban_user) {
        VxClientProxyJNI.vx_req_channel_ban_user_create(SWIGTYPE_p_p_vx_req_channel_ban_user.getCPtr(sWIGTYPE_p_p_vx_req_channel_ban_user));
    }

    public static void vx_req_channel_get_banned_users_create(SWIGTYPE_p_p_vx_req_channel_get_banned_users sWIGTYPE_p_p_vx_req_channel_get_banned_users) {
        VxClientProxyJNI.vx_req_channel_get_banned_users_create(SWIGTYPE_p_p_vx_req_channel_get_banned_users.getCPtr(sWIGTYPE_p_p_vx_req_channel_get_banned_users));
    }

    public static void vx_req_channel_kick_user_create(SWIGTYPE_p_p_vx_req_channel_kick_user sWIGTYPE_p_p_vx_req_channel_kick_user) {
        VxClientProxyJNI.vx_req_channel_kick_user_create(SWIGTYPE_p_p_vx_req_channel_kick_user.getCPtr(sWIGTYPE_p_p_vx_req_channel_kick_user));
    }

    public static void vx_req_channel_mute_all_users_create(SWIGTYPE_p_p_vx_req_channel_mute_all_users sWIGTYPE_p_p_vx_req_channel_mute_all_users) {
        VxClientProxyJNI.vx_req_channel_mute_all_users_create(SWIGTYPE_p_p_vx_req_channel_mute_all_users.getCPtr(sWIGTYPE_p_p_vx_req_channel_mute_all_users));
    }

    public static void vx_req_channel_mute_user_create(SWIGTYPE_p_p_vx_req_channel_mute_user sWIGTYPE_p_p_vx_req_channel_mute_user) {
        VxClientProxyJNI.vx_req_channel_mute_user_create(SWIGTYPE_p_p_vx_req_channel_mute_user.getCPtr(sWIGTYPE_p_p_vx_req_channel_mute_user));
    }

    public static void vx_req_channel_set_lock_mode_create(SWIGTYPE_p_p_vx_req_channel_set_lock_mode sWIGTYPE_p_p_vx_req_channel_set_lock_mode) {
        VxClientProxyJNI.vx_req_channel_set_lock_mode_create(SWIGTYPE_p_p_vx_req_channel_set_lock_mode.getCPtr(sWIGTYPE_p_p_vx_req_channel_set_lock_mode));
    }

    public static void vx_req_connector_create_create(SWIGTYPE_p_p_vx_req_connector_create sWIGTYPE_p_p_vx_req_connector_create) {
        VxClientProxyJNI.vx_req_connector_create_create(SWIGTYPE_p_p_vx_req_connector_create.getCPtr(sWIGTYPE_p_p_vx_req_connector_create));
    }

    public static void vx_req_connector_get_local_audio_info_create(SWIGTYPE_p_p_vx_req_connector_get_local_audio_info sWIGTYPE_p_p_vx_req_connector_get_local_audio_info) {
        VxClientProxyJNI.vx_req_connector_get_local_audio_info_create(SWIGTYPE_p_p_vx_req_connector_get_local_audio_info.getCPtr(sWIGTYPE_p_p_vx_req_connector_get_local_audio_info));
    }

    public static void vx_req_connector_initiate_shutdown_create(SWIGTYPE_p_p_vx_req_connector_initiate_shutdown sWIGTYPE_p_p_vx_req_connector_initiate_shutdown) {
        VxClientProxyJNI.vx_req_connector_initiate_shutdown_create(SWIGTYPE_p_p_vx_req_connector_initiate_shutdown.getCPtr(sWIGTYPE_p_p_vx_req_connector_initiate_shutdown));
    }

    public static void vx_req_connector_mute_local_mic_create(SWIGTYPE_p_p_vx_req_connector_mute_local_mic sWIGTYPE_p_p_vx_req_connector_mute_local_mic) {
        VxClientProxyJNI.vx_req_connector_mute_local_mic_create(SWIGTYPE_p_p_vx_req_connector_mute_local_mic.getCPtr(sWIGTYPE_p_p_vx_req_connector_mute_local_mic));
    }

    public static void vx_req_connector_mute_local_speaker_create(SWIGTYPE_p_p_vx_req_connector_mute_local_speaker sWIGTYPE_p_p_vx_req_connector_mute_local_speaker) {
        VxClientProxyJNI.vx_req_connector_mute_local_speaker_create(SWIGTYPE_p_p_vx_req_connector_mute_local_speaker.getCPtr(sWIGTYPE_p_p_vx_req_connector_mute_local_speaker));
    }

    public static void vx_req_connector_set_local_mic_volume_create(SWIGTYPE_p_p_vx_req_connector_set_local_mic_volume sWIGTYPE_p_p_vx_req_connector_set_local_mic_volume) {
        VxClientProxyJNI.vx_req_connector_set_local_mic_volume_create(SWIGTYPE_p_p_vx_req_connector_set_local_mic_volume.getCPtr(sWIGTYPE_p_p_vx_req_connector_set_local_mic_volume));
    }

    public static void vx_req_connector_set_local_speaker_volume_create(SWIGTYPE_p_p_vx_req_connector_set_local_speaker_volume sWIGTYPE_p_p_vx_req_connector_set_local_speaker_volume) {
        VxClientProxyJNI.vx_req_connector_set_local_speaker_volume_create(SWIGTYPE_p_p_vx_req_connector_set_local_speaker_volume.getCPtr(sWIGTYPE_p_p_vx_req_connector_set_local_speaker_volume));
    }

    public static void vx_req_session_channel_invite_user_create(SWIGTYPE_p_p_vx_req_session_channel_invite_user sWIGTYPE_p_p_vx_req_session_channel_invite_user) {
        VxClientProxyJNI.vx_req_session_channel_invite_user_create(SWIGTYPE_p_p_vx_req_session_channel_invite_user.getCPtr(sWIGTYPE_p_p_vx_req_session_channel_invite_user));
    }

    public static void vx_req_session_create_create(SWIGTYPE_p_p_vx_req_session_create sWIGTYPE_p_p_vx_req_session_create) {
        VxClientProxyJNI.vx_req_session_create_create(SWIGTYPE_p_p_vx_req_session_create.getCPtr(sWIGTYPE_p_p_vx_req_session_create));
    }

    public static void vx_req_session_media_connect_create(SWIGTYPE_p_p_vx_req_session_media_connect sWIGTYPE_p_p_vx_req_session_media_connect) {
        VxClientProxyJNI.vx_req_session_media_connect_create(SWIGTYPE_p_p_vx_req_session_media_connect.getCPtr(sWIGTYPE_p_p_vx_req_session_media_connect));
    }

    public static void vx_req_session_media_disconnect_create(SWIGTYPE_p_p_vx_req_session_media_disconnect sWIGTYPE_p_p_vx_req_session_media_disconnect) {
        VxClientProxyJNI.vx_req_session_media_disconnect_create(SWIGTYPE_p_p_vx_req_session_media_disconnect.getCPtr(sWIGTYPE_p_p_vx_req_session_media_disconnect));
    }

    public static void vx_req_session_mute_local_speaker_create(SWIGTYPE_p_p_vx_req_session_mute_local_speaker sWIGTYPE_p_p_vx_req_session_mute_local_speaker) {
        VxClientProxyJNI.vx_req_session_mute_local_speaker_create(SWIGTYPE_p_p_vx_req_session_mute_local_speaker.getCPtr(sWIGTYPE_p_p_vx_req_session_mute_local_speaker));
    }

    public static void vx_req_session_send_dtmf_create(SWIGTYPE_p_p_vx_req_session_send_dtmf sWIGTYPE_p_p_vx_req_session_send_dtmf) {
        VxClientProxyJNI.vx_req_session_send_dtmf_create(SWIGTYPE_p_p_vx_req_session_send_dtmf.getCPtr(sWIGTYPE_p_p_vx_req_session_send_dtmf));
    }

    public static void vx_req_session_send_message_create(SWIGTYPE_p_p_vx_req_session_send_message sWIGTYPE_p_p_vx_req_session_send_message) {
        VxClientProxyJNI.vx_req_session_send_message_create(SWIGTYPE_p_p_vx_req_session_send_message.getCPtr(sWIGTYPE_p_p_vx_req_session_send_message));
    }

    public static void vx_req_session_send_notification_create(SWIGTYPE_p_p_vx_req_session_send_notification sWIGTYPE_p_p_vx_req_session_send_notification) {
        VxClientProxyJNI.vx_req_session_send_notification_create(SWIGTYPE_p_p_vx_req_session_send_notification.getCPtr(sWIGTYPE_p_p_vx_req_session_send_notification));
    }

    public static void vx_req_session_set_3d_position_create(SWIGTYPE_p_p_vx_req_session_set_3d_position sWIGTYPE_p_p_vx_req_session_set_3d_position) {
        VxClientProxyJNI.vx_req_session_set_3d_position_create(SWIGTYPE_p_p_vx_req_session_set_3d_position.getCPtr(sWIGTYPE_p_p_vx_req_session_set_3d_position));
    }

    public static double vx_req_session_set_3d_position_t_get_listener_at_orientation_item(vx_req_session_set_3d_position_t com_vivox_service_vx_req_session_set_3d_position_t, int i) {
        return VxClientProxyJNI.vx_req_session_set_3d_position_t_get_listener_at_orientation_item(vx_req_session_set_3d_position_t.getCPtr(com_vivox_service_vx_req_session_set_3d_position_t), com_vivox_service_vx_req_session_set_3d_position_t, i);
    }

    public static double vx_req_session_set_3d_position_t_get_listener_left_orientation_item(vx_req_session_set_3d_position_t com_vivox_service_vx_req_session_set_3d_position_t, int i) {
        return VxClientProxyJNI.vx_req_session_set_3d_position_t_get_listener_left_orientation_item(vx_req_session_set_3d_position_t.getCPtr(com_vivox_service_vx_req_session_set_3d_position_t), com_vivox_service_vx_req_session_set_3d_position_t, i);
    }

    public static double vx_req_session_set_3d_position_t_get_listener_position_item(vx_req_session_set_3d_position_t com_vivox_service_vx_req_session_set_3d_position_t, int i) {
        return VxClientProxyJNI.vx_req_session_set_3d_position_t_get_listener_position_item(vx_req_session_set_3d_position_t.getCPtr(com_vivox_service_vx_req_session_set_3d_position_t), com_vivox_service_vx_req_session_set_3d_position_t, i);
    }

    public static double vx_req_session_set_3d_position_t_get_listener_up_orientation_item(vx_req_session_set_3d_position_t com_vivox_service_vx_req_session_set_3d_position_t, int i) {
        return VxClientProxyJNI.vx_req_session_set_3d_position_t_get_listener_up_orientation_item(vx_req_session_set_3d_position_t.getCPtr(com_vivox_service_vx_req_session_set_3d_position_t), com_vivox_service_vx_req_session_set_3d_position_t, i);
    }

    public static double vx_req_session_set_3d_position_t_get_listener_velocity_item(vx_req_session_set_3d_position_t com_vivox_service_vx_req_session_set_3d_position_t, int i) {
        return VxClientProxyJNI.vx_req_session_set_3d_position_t_get_listener_velocity_item(vx_req_session_set_3d_position_t.getCPtr(com_vivox_service_vx_req_session_set_3d_position_t), com_vivox_service_vx_req_session_set_3d_position_t, i);
    }

    public static double vx_req_session_set_3d_position_t_get_speaker_at_orientation_item(vx_req_session_set_3d_position_t com_vivox_service_vx_req_session_set_3d_position_t, int i) {
        return VxClientProxyJNI.vx_req_session_set_3d_position_t_get_speaker_at_orientation_item(vx_req_session_set_3d_position_t.getCPtr(com_vivox_service_vx_req_session_set_3d_position_t), com_vivox_service_vx_req_session_set_3d_position_t, i);
    }

    public static double vx_req_session_set_3d_position_t_get_speaker_left_orientation_item(vx_req_session_set_3d_position_t com_vivox_service_vx_req_session_set_3d_position_t, int i) {
        return VxClientProxyJNI.vx_req_session_set_3d_position_t_get_speaker_left_orientation_item(vx_req_session_set_3d_position_t.getCPtr(com_vivox_service_vx_req_session_set_3d_position_t), com_vivox_service_vx_req_session_set_3d_position_t, i);
    }

    public static double vx_req_session_set_3d_position_t_get_speaker_position_item(vx_req_session_set_3d_position_t com_vivox_service_vx_req_session_set_3d_position_t, int i) {
        return VxClientProxyJNI.vx_req_session_set_3d_position_t_get_speaker_position_item(vx_req_session_set_3d_position_t.getCPtr(com_vivox_service_vx_req_session_set_3d_position_t), com_vivox_service_vx_req_session_set_3d_position_t, i);
    }

    public static double vx_req_session_set_3d_position_t_get_speaker_up_orientation_item(vx_req_session_set_3d_position_t com_vivox_service_vx_req_session_set_3d_position_t, int i) {
        return VxClientProxyJNI.vx_req_session_set_3d_position_t_get_speaker_up_orientation_item(vx_req_session_set_3d_position_t.getCPtr(com_vivox_service_vx_req_session_set_3d_position_t), com_vivox_service_vx_req_session_set_3d_position_t, i);
    }

    public static double vx_req_session_set_3d_position_t_get_speaker_velocity_item(vx_req_session_set_3d_position_t com_vivox_service_vx_req_session_set_3d_position_t, int i) {
        return VxClientProxyJNI.vx_req_session_set_3d_position_t_get_speaker_velocity_item(vx_req_session_set_3d_position_t.getCPtr(com_vivox_service_vx_req_session_set_3d_position_t), com_vivox_service_vx_req_session_set_3d_position_t, i);
    }

    public static void vx_req_session_set_3d_position_t_set_listener_at_orientation_item(vx_req_session_set_3d_position_t com_vivox_service_vx_req_session_set_3d_position_t, int i, double d) {
        VxClientProxyJNI.vx_req_session_set_3d_position_t_set_listener_at_orientation_item(vx_req_session_set_3d_position_t.getCPtr(com_vivox_service_vx_req_session_set_3d_position_t), com_vivox_service_vx_req_session_set_3d_position_t, i, d);
    }

    public static void vx_req_session_set_3d_position_t_set_listener_left_orientation_item(vx_req_session_set_3d_position_t com_vivox_service_vx_req_session_set_3d_position_t, int i, double d) {
        VxClientProxyJNI.vx_req_session_set_3d_position_t_set_listener_left_orientation_item(vx_req_session_set_3d_position_t.getCPtr(com_vivox_service_vx_req_session_set_3d_position_t), com_vivox_service_vx_req_session_set_3d_position_t, i, d);
    }

    public static void vx_req_session_set_3d_position_t_set_listener_position_item(vx_req_session_set_3d_position_t com_vivox_service_vx_req_session_set_3d_position_t, int i, double d) {
        VxClientProxyJNI.vx_req_session_set_3d_position_t_set_listener_position_item(vx_req_session_set_3d_position_t.getCPtr(com_vivox_service_vx_req_session_set_3d_position_t), com_vivox_service_vx_req_session_set_3d_position_t, i, d);
    }

    public static void vx_req_session_set_3d_position_t_set_listener_up_orientation_item(vx_req_session_set_3d_position_t com_vivox_service_vx_req_session_set_3d_position_t, int i, double d) {
        VxClientProxyJNI.vx_req_session_set_3d_position_t_set_listener_up_orientation_item(vx_req_session_set_3d_position_t.getCPtr(com_vivox_service_vx_req_session_set_3d_position_t), com_vivox_service_vx_req_session_set_3d_position_t, i, d);
    }

    public static void vx_req_session_set_3d_position_t_set_listener_velocity_item(vx_req_session_set_3d_position_t com_vivox_service_vx_req_session_set_3d_position_t, int i, double d) {
        VxClientProxyJNI.vx_req_session_set_3d_position_t_set_listener_velocity_item(vx_req_session_set_3d_position_t.getCPtr(com_vivox_service_vx_req_session_set_3d_position_t), com_vivox_service_vx_req_session_set_3d_position_t, i, d);
    }

    public static void vx_req_session_set_3d_position_t_set_speaker_at_orientation_item(vx_req_session_set_3d_position_t com_vivox_service_vx_req_session_set_3d_position_t, int i, double d) {
        VxClientProxyJNI.vx_req_session_set_3d_position_t_set_speaker_at_orientation_item(vx_req_session_set_3d_position_t.getCPtr(com_vivox_service_vx_req_session_set_3d_position_t), com_vivox_service_vx_req_session_set_3d_position_t, i, d);
    }

    public static void vx_req_session_set_3d_position_t_set_speaker_left_orientation_item(vx_req_session_set_3d_position_t com_vivox_service_vx_req_session_set_3d_position_t, int i, double d) {
        VxClientProxyJNI.vx_req_session_set_3d_position_t_set_speaker_left_orientation_item(vx_req_session_set_3d_position_t.getCPtr(com_vivox_service_vx_req_session_set_3d_position_t), com_vivox_service_vx_req_session_set_3d_position_t, i, d);
    }

    public static void vx_req_session_set_3d_position_t_set_speaker_position_item(vx_req_session_set_3d_position_t com_vivox_service_vx_req_session_set_3d_position_t, int i, double d) {
        VxClientProxyJNI.vx_req_session_set_3d_position_t_set_speaker_position_item(vx_req_session_set_3d_position_t.getCPtr(com_vivox_service_vx_req_session_set_3d_position_t), com_vivox_service_vx_req_session_set_3d_position_t, i, d);
    }

    public static void vx_req_session_set_3d_position_t_set_speaker_up_orientation_item(vx_req_session_set_3d_position_t com_vivox_service_vx_req_session_set_3d_position_t, int i, double d) {
        VxClientProxyJNI.vx_req_session_set_3d_position_t_set_speaker_up_orientation_item(vx_req_session_set_3d_position_t.getCPtr(com_vivox_service_vx_req_session_set_3d_position_t), com_vivox_service_vx_req_session_set_3d_position_t, i, d);
    }

    public static void vx_req_session_set_3d_position_t_set_speaker_velocity_item(vx_req_session_set_3d_position_t com_vivox_service_vx_req_session_set_3d_position_t, int i, double d) {
        VxClientProxyJNI.vx_req_session_set_3d_position_t_set_speaker_velocity_item(vx_req_session_set_3d_position_t.getCPtr(com_vivox_service_vx_req_session_set_3d_position_t), com_vivox_service_vx_req_session_set_3d_position_t, i, d);
    }

    public static void vx_req_session_set_local_speaker_volume_create(SWIGTYPE_p_p_vx_req_session_set_local_speaker_volume sWIGTYPE_p_p_vx_req_session_set_local_speaker_volume) {
        VxClientProxyJNI.vx_req_session_set_local_speaker_volume_create(SWIGTYPE_p_p_vx_req_session_set_local_speaker_volume.getCPtr(sWIGTYPE_p_p_vx_req_session_set_local_speaker_volume));
    }

    public static void vx_req_session_set_participant_mute_for_me_create(SWIGTYPE_p_p_vx_req_session_set_participant_mute_for_me sWIGTYPE_p_p_vx_req_session_set_participant_mute_for_me) {
        VxClientProxyJNI.vx_req_session_set_participant_mute_for_me_create(SWIGTYPE_p_p_vx_req_session_set_participant_mute_for_me.getCPtr(sWIGTYPE_p_p_vx_req_session_set_participant_mute_for_me));
    }

    public static void vx_req_session_set_participant_volume_for_me_create(SWIGTYPE_p_p_vx_req_session_set_participant_volume_for_me sWIGTYPE_p_p_vx_req_session_set_participant_volume_for_me) {
        VxClientProxyJNI.vx_req_session_set_participant_volume_for_me_create(SWIGTYPE_p_p_vx_req_session_set_participant_volume_for_me.getCPtr(sWIGTYPE_p_p_vx_req_session_set_participant_volume_for_me));
    }

    public static void vx_req_session_set_voice_font_create(SWIGTYPE_p_p_vx_req_session_set_voice_font sWIGTYPE_p_p_vx_req_session_set_voice_font) {
        VxClientProxyJNI.vx_req_session_set_voice_font_create(SWIGTYPE_p_p_vx_req_session_set_voice_font.getCPtr(sWIGTYPE_p_p_vx_req_session_set_voice_font));
    }

    public static void vx_req_session_terminate_create(SWIGTYPE_p_p_vx_req_session_terminate sWIGTYPE_p_p_vx_req_session_terminate) {
        VxClientProxyJNI.vx_req_session_terminate_create(SWIGTYPE_p_p_vx_req_session_terminate.getCPtr(sWIGTYPE_p_p_vx_req_session_terminate));
    }

    public static void vx_req_session_text_connect_create(SWIGTYPE_p_p_vx_req_session_text_connect sWIGTYPE_p_p_vx_req_session_text_connect) {
        VxClientProxyJNI.vx_req_session_text_connect_create(SWIGTYPE_p_p_vx_req_session_text_connect.getCPtr(sWIGTYPE_p_p_vx_req_session_text_connect));
    }

    public static void vx_req_session_text_disconnect_create(SWIGTYPE_p_p_vx_req_session_text_disconnect sWIGTYPE_p_p_vx_req_session_text_disconnect) {
        VxClientProxyJNI.vx_req_session_text_disconnect_create(SWIGTYPE_p_p_vx_req_session_text_disconnect.getCPtr(sWIGTYPE_p_p_vx_req_session_text_disconnect));
    }

    public static void vx_req_sessiongroup_add_session_create(SWIGTYPE_p_p_vx_req_sessiongroup_add_session sWIGTYPE_p_p_vx_req_sessiongroup_add_session) {
        VxClientProxyJNI.vx_req_sessiongroup_add_session_create(SWIGTYPE_p_p_vx_req_sessiongroup_add_session.getCPtr(sWIGTYPE_p_p_vx_req_sessiongroup_add_session));
    }

    public static void vx_req_sessiongroup_control_audio_injection_create(SWIGTYPE_p_p_vx_req_sessiongroup_control_audio_injection sWIGTYPE_p_p_vx_req_sessiongroup_control_audio_injection) {
        VxClientProxyJNI.vx_req_sessiongroup_control_audio_injection_create(SWIGTYPE_p_p_vx_req_sessiongroup_control_audio_injection.getCPtr(sWIGTYPE_p_p_vx_req_sessiongroup_control_audio_injection));
    }

    public static void vx_req_sessiongroup_control_playback_create(SWIGTYPE_p_p_vx_req_sessiongroup_control_playback sWIGTYPE_p_p_vx_req_sessiongroup_control_playback) {
        VxClientProxyJNI.vx_req_sessiongroup_control_playback_create(SWIGTYPE_p_p_vx_req_sessiongroup_control_playback.getCPtr(sWIGTYPE_p_p_vx_req_sessiongroup_control_playback));
    }

    public static void vx_req_sessiongroup_control_recording_create(SWIGTYPE_p_p_vx_req_sessiongroup_control_recording sWIGTYPE_p_p_vx_req_sessiongroup_control_recording) {
        VxClientProxyJNI.vx_req_sessiongroup_control_recording_create(SWIGTYPE_p_p_vx_req_sessiongroup_control_recording.getCPtr(sWIGTYPE_p_p_vx_req_sessiongroup_control_recording));
    }

    public static void vx_req_sessiongroup_create_create(SWIGTYPE_p_p_vx_req_sessiongroup_create sWIGTYPE_p_p_vx_req_sessiongroup_create) {
        VxClientProxyJNI.vx_req_sessiongroup_create_create(SWIGTYPE_p_p_vx_req_sessiongroup_create.getCPtr(sWIGTYPE_p_p_vx_req_sessiongroup_create));
    }

    public static void vx_req_sessiongroup_get_stats_create(SWIGTYPE_p_p_vx_req_sessiongroup_get_stats sWIGTYPE_p_p_vx_req_sessiongroup_get_stats) {
        VxClientProxyJNI.vx_req_sessiongroup_get_stats_create(SWIGTYPE_p_p_vx_req_sessiongroup_get_stats.getCPtr(sWIGTYPE_p_p_vx_req_sessiongroup_get_stats));
    }

    public static void vx_req_sessiongroup_remove_session_create(SWIGTYPE_p_p_vx_req_sessiongroup_remove_session sWIGTYPE_p_p_vx_req_sessiongroup_remove_session) {
        VxClientProxyJNI.vx_req_sessiongroup_remove_session_create(SWIGTYPE_p_p_vx_req_sessiongroup_remove_session.getCPtr(sWIGTYPE_p_p_vx_req_sessiongroup_remove_session));
    }

    public static void vx_req_sessiongroup_reset_focus_create(SWIGTYPE_p_p_vx_req_sessiongroup_reset_focus sWIGTYPE_p_p_vx_req_sessiongroup_reset_focus) {
        VxClientProxyJNI.vx_req_sessiongroup_reset_focus_create(SWIGTYPE_p_p_vx_req_sessiongroup_reset_focus.getCPtr(sWIGTYPE_p_p_vx_req_sessiongroup_reset_focus));
    }

    public static void vx_req_sessiongroup_set_focus_create(SWIGTYPE_p_p_vx_req_sessiongroup_set_focus sWIGTYPE_p_p_vx_req_sessiongroup_set_focus) {
        VxClientProxyJNI.vx_req_sessiongroup_set_focus_create(SWIGTYPE_p_p_vx_req_sessiongroup_set_focus.getCPtr(sWIGTYPE_p_p_vx_req_sessiongroup_set_focus));
    }

    public static void vx_req_sessiongroup_set_playback_options_create(SWIGTYPE_p_p_vx_req_sessiongroup_set_playback_options sWIGTYPE_p_p_vx_req_sessiongroup_set_playback_options) {
        VxClientProxyJNI.vx_req_sessiongroup_set_playback_options_create(SWIGTYPE_p_p_vx_req_sessiongroup_set_playback_options.getCPtr(sWIGTYPE_p_p_vx_req_sessiongroup_set_playback_options));
    }

    public static void vx_req_sessiongroup_set_session_3d_position_create(SWIGTYPE_p_p_vx_req_sessiongroup_set_session_3d_position sWIGTYPE_p_p_vx_req_sessiongroup_set_session_3d_position) {
        VxClientProxyJNI.vx_req_sessiongroup_set_session_3d_position_create(SWIGTYPE_p_p_vx_req_sessiongroup_set_session_3d_position.getCPtr(sWIGTYPE_p_p_vx_req_sessiongroup_set_session_3d_position));
    }

    public static double vx_req_sessiongroup_set_session_3d_position_t_get_speaker_position_item(vx_req_sessiongroup_set_session_3d_position_t com_vivox_service_vx_req_sessiongroup_set_session_3d_position_t, int i) {
        return VxClientProxyJNI.vx_req_sessiongroup_set_session_3d_position_t_get_speaker_position_item(vx_req_sessiongroup_set_session_3d_position_t.getCPtr(com_vivox_service_vx_req_sessiongroup_set_session_3d_position_t), com_vivox_service_vx_req_sessiongroup_set_session_3d_position_t, i);
    }

    public static void vx_req_sessiongroup_set_session_3d_position_t_set_speaker_position_item(vx_req_sessiongroup_set_session_3d_position_t com_vivox_service_vx_req_sessiongroup_set_session_3d_position_t, int i, double d) {
        VxClientProxyJNI.vx_req_sessiongroup_set_session_3d_position_t_set_speaker_position_item(vx_req_sessiongroup_set_session_3d_position_t.getCPtr(com_vivox_service_vx_req_sessiongroup_set_session_3d_position_t), com_vivox_service_vx_req_sessiongroup_set_session_3d_position_t, i, d);
    }

    public static void vx_req_sessiongroup_set_tx_all_sessions_create(SWIGTYPE_p_p_vx_req_sessiongroup_set_tx_all_sessions sWIGTYPE_p_p_vx_req_sessiongroup_set_tx_all_sessions) {
        VxClientProxyJNI.vx_req_sessiongroup_set_tx_all_sessions_create(SWIGTYPE_p_p_vx_req_sessiongroup_set_tx_all_sessions.getCPtr(sWIGTYPE_p_p_vx_req_sessiongroup_set_tx_all_sessions));
    }

    public static void vx_req_sessiongroup_set_tx_no_session_create(SWIGTYPE_p_p_vx_req_sessiongroup_set_tx_no_session sWIGTYPE_p_p_vx_req_sessiongroup_set_tx_no_session) {
        VxClientProxyJNI.vx_req_sessiongroup_set_tx_no_session_create(SWIGTYPE_p_p_vx_req_sessiongroup_set_tx_no_session.getCPtr(sWIGTYPE_p_p_vx_req_sessiongroup_set_tx_no_session));
    }

    public static void vx_req_sessiongroup_set_tx_session_create(SWIGTYPE_p_p_vx_req_sessiongroup_set_tx_session sWIGTYPE_p_p_vx_req_sessiongroup_set_tx_session) {
        VxClientProxyJNI.vx_req_sessiongroup_set_tx_session_create(SWIGTYPE_p_p_vx_req_sessiongroup_set_tx_session.getCPtr(sWIGTYPE_p_p_vx_req_sessiongroup_set_tx_session));
    }

    public static void vx_req_sessiongroup_terminate_create(SWIGTYPE_p_p_vx_req_sessiongroup_terminate sWIGTYPE_p_p_vx_req_sessiongroup_terminate) {
        VxClientProxyJNI.vx_req_sessiongroup_terminate_create(SWIGTYPE_p_p_vx_req_sessiongroup_terminate.getCPtr(sWIGTYPE_p_p_vx_req_sessiongroup_terminate));
    }

    public static void vx_req_sessiongroup_unset_focus_create(SWIGTYPE_p_p_vx_req_sessiongroup_unset_focus sWIGTYPE_p_p_vx_req_sessiongroup_unset_focus) {
        VxClientProxyJNI.vx_req_sessiongroup_unset_focus_create(SWIGTYPE_p_p_vx_req_sessiongroup_unset_focus.getCPtr(sWIGTYPE_p_p_vx_req_sessiongroup_unset_focus));
    }

    public static void vx_request_to_xml(SWIGTYPE_p_void sWIGTYPE_p_void, SWIGTYPE_p_p_char sWIGTYPE_p_p_char) {
        VxClientProxyJNI.vx_request_to_xml(SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void), SWIGTYPE_p_p_char.getCPtr(sWIGTYPE_p_p_char));
    }

    public static vx_buddy_t vx_resp_account_buddy_search_t_get_buddies_item(vx_resp_account_buddy_search_t com_vivox_service_vx_resp_account_buddy_search_t, int i) {
        long vx_resp_account_buddy_search_t_get_buddies_item = VxClientProxyJNI.vx_resp_account_buddy_search_t_get_buddies_item(vx_resp_account_buddy_search_t.getCPtr(com_vivox_service_vx_resp_account_buddy_search_t), com_vivox_service_vx_resp_account_buddy_search_t, i);
        if (vx_resp_account_buddy_search_t_get_buddies_item == 0) {
            return null;
        }
        return new vx_buddy_t(vx_resp_account_buddy_search_t_get_buddies_item, false);
    }

    public static vx_channel_favorite_t vx_resp_account_channel_favorites_get_list_t_get_favorites_item(vx_resp_account_channel_favorites_get_list_t com_vivox_service_vx_resp_account_channel_favorites_get_list_t, int i) {
        long vx_resp_account_channel_favorites_get_list_t_get_favorites_item = VxClientProxyJNI.vx_resp_account_channel_favorites_get_list_t_get_favorites_item(vx_resp_account_channel_favorites_get_list_t.getCPtr(com_vivox_service_vx_resp_account_channel_favorites_get_list_t), com_vivox_service_vx_resp_account_channel_favorites_get_list_t, i);
        if (vx_resp_account_channel_favorites_get_list_t_get_favorites_item == 0) {
            return null;
        }
        return new vx_channel_favorite_t(vx_resp_account_channel_favorites_get_list_t_get_favorites_item, false);
    }

    public static vx_channel_favorite_group_t vx_resp_account_channel_favorites_get_list_t_get_groups_item(vx_resp_account_channel_favorites_get_list_t com_vivox_service_vx_resp_account_channel_favorites_get_list_t, int i) {
        long vx_resp_account_channel_favorites_get_list_t_get_groups_item = VxClientProxyJNI.vx_resp_account_channel_favorites_get_list_t_get_groups_item(vx_resp_account_channel_favorites_get_list_t.getCPtr(com_vivox_service_vx_resp_account_channel_favorites_get_list_t), com_vivox_service_vx_resp_account_channel_favorites_get_list_t, i);
        if (vx_resp_account_channel_favorites_get_list_t_get_groups_item == 0) {
            return null;
        }
        return new vx_channel_favorite_group_t(vx_resp_account_channel_favorites_get_list_t_get_groups_item, false);
    }

    public static vx_participant_t vx_resp_account_channel_get_acl_t_get_participants_item(vx_resp_account_channel_get_acl_t com_vivox_service_vx_resp_account_channel_get_acl_t, int i) {
        long vx_resp_account_channel_get_acl_t_get_participants_item = VxClientProxyJNI.vx_resp_account_channel_get_acl_t_get_participants_item(vx_resp_account_channel_get_acl_t.getCPtr(com_vivox_service_vx_resp_account_channel_get_acl_t), com_vivox_service_vx_resp_account_channel_get_acl_t, i);
        if (vx_resp_account_channel_get_acl_t_get_participants_item == 0) {
            return null;
        }
        return new vx_participant_t(vx_resp_account_channel_get_acl_t_get_participants_item, false);
    }

    public static vx_participant_t vx_resp_account_channel_get_moderators_t_get_participants_item(vx_resp_account_channel_get_moderators_t com_vivox_service_vx_resp_account_channel_get_moderators_t, int i) {
        long vx_resp_account_channel_get_moderators_t_get_participants_item = VxClientProxyJNI.vx_resp_account_channel_get_moderators_t_get_participants_item(vx_resp_account_channel_get_moderators_t.getCPtr(com_vivox_service_vx_resp_account_channel_get_moderators_t), com_vivox_service_vx_resp_account_channel_get_moderators_t, i);
        if (vx_resp_account_channel_get_moderators_t_get_participants_item == 0) {
            return null;
        }
        return new vx_participant_t(vx_resp_account_channel_get_moderators_t_get_participants_item, false);
    }

    public static vx_participant_t vx_resp_account_channel_get_participants_t_get_participants_item(vx_resp_account_channel_get_participants_t com_vivox_service_vx_resp_account_channel_get_participants_t, int i) {
        long vx_resp_account_channel_get_participants_t_get_participants_item = VxClientProxyJNI.vx_resp_account_channel_get_participants_t_get_participants_item(vx_resp_account_channel_get_participants_t.getCPtr(com_vivox_service_vx_resp_account_channel_get_participants_t), com_vivox_service_vx_resp_account_channel_get_participants_t, i);
        if (vx_resp_account_channel_get_participants_t_get_participants_item == 0) {
            return null;
        }
        return new vx_participant_t(vx_resp_account_channel_get_participants_t_get_participants_item, false);
    }

    public static vx_channel_t vx_resp_account_channel_search_t_get_channels_item(vx_resp_account_channel_search_t com_vivox_service_vx_resp_account_channel_search_t, int i) {
        long vx_resp_account_channel_search_t_get_channels_item = VxClientProxyJNI.vx_resp_account_channel_search_t_get_channels_item(vx_resp_account_channel_search_t.getCPtr(com_vivox_service_vx_resp_account_channel_search_t), com_vivox_service_vx_resp_account_channel_search_t, i);
        if (vx_resp_account_channel_search_t_get_channels_item == 0) {
            return null;
        }
        return new vx_channel_t(vx_resp_account_channel_search_t_get_channels_item, false);
    }

    public static vx_voice_font_t vx_resp_account_get_session_fonts_t_get_session_fonts_item(vx_resp_account_get_session_fonts_t com_vivox_service_vx_resp_account_get_session_fonts_t, int i) {
        long vx_resp_account_get_session_fonts_t_get_session_fonts_item = VxClientProxyJNI.vx_resp_account_get_session_fonts_t_get_session_fonts_item(vx_resp_account_get_session_fonts_t.getCPtr(com_vivox_service_vx_resp_account_get_session_fonts_t), com_vivox_service_vx_resp_account_get_session_fonts_t, i);
        if (vx_resp_account_get_session_fonts_t_get_session_fonts_item == 0) {
            return null;
        }
        return new vx_voice_font_t(vx_resp_account_get_session_fonts_t_get_session_fonts_item, false);
    }

    public static vx_voice_font_t vx_resp_account_get_template_fonts_t_get_template_fonts_item(vx_resp_account_get_template_fonts_t com_vivox_service_vx_resp_account_get_template_fonts_t, int i) {
        long vx_resp_account_get_template_fonts_t_get_template_fonts_item = VxClientProxyJNI.vx_resp_account_get_template_fonts_t_get_template_fonts_item(vx_resp_account_get_template_fonts_t.getCPtr(com_vivox_service_vx_resp_account_get_template_fonts_t), com_vivox_service_vx_resp_account_get_template_fonts_t, i);
        if (vx_resp_account_get_template_fonts_t_get_template_fonts_item == 0) {
            return null;
        }
        return new vx_voice_font_t(vx_resp_account_get_template_fonts_t_get_template_fonts_item, false);
    }

    public static vx_auto_accept_rule_t vx_resp_account_list_auto_accept_rules_t_get_auto_accept_rules_item(vx_resp_account_list_auto_accept_rules_t com_vivox_service_vx_resp_account_list_auto_accept_rules_t, int i) {
        long vx_resp_account_list_auto_accept_rules_t_get_auto_accept_rules_item = VxClientProxyJNI.vx_resp_account_list_auto_accept_rules_t_get_auto_accept_rules_item(vx_resp_account_list_auto_accept_rules_t.getCPtr(com_vivox_service_vx_resp_account_list_auto_accept_rules_t), com_vivox_service_vx_resp_account_list_auto_accept_rules_t, i);
        if (vx_resp_account_list_auto_accept_rules_t_get_auto_accept_rules_item == 0) {
            return null;
        }
        return new vx_auto_accept_rule_t(vx_resp_account_list_auto_accept_rules_t_get_auto_accept_rules_item, false);
    }

    public static vx_block_rule_t vx_resp_account_list_block_rules_t_get_block_rules_item(vx_resp_account_list_block_rules_t com_vivox_service_vx_resp_account_list_block_rules_t, int i) {
        long vx_resp_account_list_block_rules_t_get_block_rules_item = VxClientProxyJNI.vx_resp_account_list_block_rules_t_get_block_rules_item(vx_resp_account_list_block_rules_t.getCPtr(com_vivox_service_vx_resp_account_list_block_rules_t), com_vivox_service_vx_resp_account_list_block_rules_t, i);
        if (vx_resp_account_list_block_rules_t_get_block_rules_item == 0) {
            return null;
        }
        return new vx_block_rule_t(vx_resp_account_list_block_rules_t_get_block_rules_item, false);
    }

    public static vx_buddy_t vx_resp_account_list_buddies_and_groups_t_get_buddies_item(vx_resp_account_list_buddies_and_groups_t com_vivox_service_vx_resp_account_list_buddies_and_groups_t, int i) {
        long vx_resp_account_list_buddies_and_groups_t_get_buddies_item = VxClientProxyJNI.vx_resp_account_list_buddies_and_groups_t_get_buddies_item(vx_resp_account_list_buddies_and_groups_t.getCPtr(com_vivox_service_vx_resp_account_list_buddies_and_groups_t), com_vivox_service_vx_resp_account_list_buddies_and_groups_t, i);
        if (vx_resp_account_list_buddies_and_groups_t_get_buddies_item == 0) {
            return null;
        }
        return new vx_buddy_t(vx_resp_account_list_buddies_and_groups_t_get_buddies_item, false);
    }

    public static vx_group_t vx_resp_account_list_buddies_and_groups_t_get_groups_item(vx_resp_account_list_buddies_and_groups_t com_vivox_service_vx_resp_account_list_buddies_and_groups_t, int i) {
        long vx_resp_account_list_buddies_and_groups_t_get_groups_item = VxClientProxyJNI.vx_resp_account_list_buddies_and_groups_t_get_groups_item(vx_resp_account_list_buddies_and_groups_t.getCPtr(com_vivox_service_vx_resp_account_list_buddies_and_groups_t), com_vivox_service_vx_resp_account_list_buddies_and_groups_t, i);
        if (vx_resp_account_list_buddies_and_groups_t_get_groups_item == 0) {
            return null;
        }
        return new vx_group_t(vx_resp_account_list_buddies_and_groups_t_get_groups_item, false);
    }

    public static vx_connectivity_test_result_t vx_resp_aux_connectivity_info_t_get_test_results_item(vx_resp_aux_connectivity_info_t com_vivox_service_vx_resp_aux_connectivity_info_t, int i) {
        long vx_resp_aux_connectivity_info_t_get_test_results_item = VxClientProxyJNI.vx_resp_aux_connectivity_info_t_get_test_results_item(vx_resp_aux_connectivity_info_t.getCPtr(com_vivox_service_vx_resp_aux_connectivity_info_t), com_vivox_service_vx_resp_aux_connectivity_info_t, i);
        if (vx_resp_aux_connectivity_info_t_get_test_results_item == 0) {
            return null;
        }
        return new vx_connectivity_test_result_t(vx_resp_aux_connectivity_info_t_get_test_results_item, false);
    }

    public static vx_state_connector_t vx_resp_aux_diagnostic_state_dump_t_get_state_connectors_item(vx_resp_aux_diagnostic_state_dump_t com_vivox_service_vx_resp_aux_diagnostic_state_dump_t, int i) {
        long vx_resp_aux_diagnostic_state_dump_t_get_state_connectors_item = VxClientProxyJNI.vx_resp_aux_diagnostic_state_dump_t_get_state_connectors_item(vx_resp_aux_diagnostic_state_dump_t.getCPtr(com_vivox_service_vx_resp_aux_diagnostic_state_dump_t), com_vivox_service_vx_resp_aux_diagnostic_state_dump_t, i);
        if (vx_resp_aux_diagnostic_state_dump_t_get_state_connectors_item == 0) {
            return null;
        }
        return new vx_state_connector_t(vx_resp_aux_diagnostic_state_dump_t_get_state_connectors_item, false);
    }

    public static vx_device_t vx_resp_aux_get_capture_devices_t_get_capture_devices_item(vx_resp_aux_get_capture_devices_t com_vivox_service_vx_resp_aux_get_capture_devices_t, int i) {
        long vx_resp_aux_get_capture_devices_t_get_capture_devices_item = VxClientProxyJNI.vx_resp_aux_get_capture_devices_t_get_capture_devices_item(vx_resp_aux_get_capture_devices_t.getCPtr(com_vivox_service_vx_resp_aux_get_capture_devices_t), com_vivox_service_vx_resp_aux_get_capture_devices_t, i);
        if (vx_resp_aux_get_capture_devices_t_get_capture_devices_item == 0) {
            return null;
        }
        return new vx_device_t(vx_resp_aux_get_capture_devices_t_get_capture_devices_item, false);
    }

    public static vx_device_t vx_resp_aux_get_render_devices_t_get_render_devices_item(vx_resp_aux_get_render_devices_t com_vivox_service_vx_resp_aux_get_render_devices_t, int i) {
        long vx_resp_aux_get_render_devices_t_get_render_devices_item = VxClientProxyJNI.vx_resp_aux_get_render_devices_t_get_render_devices_item(vx_resp_aux_get_render_devices_t.getCPtr(com_vivox_service_vx_resp_aux_get_render_devices_t), com_vivox_service_vx_resp_aux_get_render_devices_t, i);
        if (vx_resp_aux_get_render_devices_t_get_render_devices_item == 0) {
            return null;
        }
        return new vx_device_t(vx_resp_aux_get_render_devices_t_get_render_devices_item, false);
    }

    public static vx_participant_t vx_resp_channel_get_banned_users_t_get_banned_users_item(vx_resp_channel_get_banned_users_t com_vivox_service_vx_resp_channel_get_banned_users_t, int i) {
        long vx_resp_channel_get_banned_users_t_get_banned_users_item = VxClientProxyJNI.vx_resp_channel_get_banned_users_t_get_banned_users_item(vx_resp_channel_get_banned_users_t.getCPtr(com_vivox_service_vx_resp_channel_get_banned_users_t), com_vivox_service_vx_resp_channel_get_banned_users_t, i);
        if (vx_resp_channel_get_banned_users_t_get_banned_users_item == 0) {
            return null;
        }
        return new vx_participant_t(vx_resp_channel_get_banned_users_t_get_banned_users_item, false);
    }

    public static void vx_response_to_xml(SWIGTYPE_p_void sWIGTYPE_p_void, SWIGTYPE_p_p_char sWIGTYPE_p_p_char) {
        VxClientProxyJNI.vx_response_to_xml(SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void), SWIGTYPE_p_p_char.getCPtr(sWIGTYPE_p_p_char));
    }

    public static int vx_set_cert_data(String str) {
        return VxClientProxyJNI.vx_set_cert_data(str);
    }

    public static int vx_set_cert_data_dir(String str) {
        return VxClientProxyJNI.vx_set_cert_data_dir(str);
    }

    public static void vx_set_crash_dump_generation_enabled(int i) {
        VxClientProxyJNI.vx_set_crash_dump_generation_enabled(i);
    }

    public static int vx_set_out_of_process_server_address(String str, int i) {
        return VxClientProxyJNI.vx_set_out_of_process_server_address(str, i);
    }

    public static int vx_set_preferred_codec(int i) {
        return VxClientProxyJNI.vx_set_preferred_codec(i);
    }

    public static void vx_state_account_create(SWIGTYPE_p_p_vx_state_account sWIGTYPE_p_p_vx_state_account) {
        VxClientProxyJNI.vx_state_account_create(SWIGTYPE_p_p_vx_state_account.getCPtr(sWIGTYPE_p_p_vx_state_account));
    }

    public static void vx_state_account_free(vx_state_account_t com_vivox_service_vx_state_account_t) {
        VxClientProxyJNI.vx_state_account_free(vx_state_account_t.getCPtr(com_vivox_service_vx_state_account_t), com_vivox_service_vx_state_account_t);
    }

    public static void vx_state_account_list_create(int i, SWIGTYPE_p_p_p_vx_state_account sWIGTYPE_p_p_p_vx_state_account) {
        VxClientProxyJNI.vx_state_account_list_create(i, SWIGTYPE_p_p_p_vx_state_account.getCPtr(sWIGTYPE_p_p_p_vx_state_account));
    }

    public static void vx_state_account_list_free(SWIGTYPE_p_p_vx_state_account sWIGTYPE_p_p_vx_state_account, int i) {
        VxClientProxyJNI.vx_state_account_list_free(SWIGTYPE_p_p_vx_state_account.getCPtr(sWIGTYPE_p_p_vx_state_account), i);
    }

    public static vx_state_sessiongroup_t vx_state_account_t_get_state_sessiongroups_item(vx_state_account_t com_vivox_service_vx_state_account_t, int i) {
        long vx_state_account_t_get_state_sessiongroups_item = VxClientProxyJNI.vx_state_account_t_get_state_sessiongroups_item(vx_state_account_t.getCPtr(com_vivox_service_vx_state_account_t), com_vivox_service_vx_state_account_t, i);
        if (vx_state_account_t_get_state_sessiongroups_item == 0) {
            return null;
        }
        return new vx_state_sessiongroup_t(vx_state_account_t_get_state_sessiongroups_item, false);
    }

    public static void vx_state_buddy_contact_create(SWIGTYPE_p_p_vx_state_buddy_contact sWIGTYPE_p_p_vx_state_buddy_contact) {
        VxClientProxyJNI.vx_state_buddy_contact_create(SWIGTYPE_p_p_vx_state_buddy_contact.getCPtr(sWIGTYPE_p_p_vx_state_buddy_contact));
    }

    public static void vx_state_buddy_contact_free(vx_state_buddy_contact_t com_vivox_service_vx_state_buddy_contact_t) {
        VxClientProxyJNI.vx_state_buddy_contact_free(vx_state_buddy_contact_t.getCPtr(com_vivox_service_vx_state_buddy_contact_t), com_vivox_service_vx_state_buddy_contact_t);
    }

    public static void vx_state_buddy_contact_list_create(int i, SWIGTYPE_p_p_p_vx_state_buddy_contact sWIGTYPE_p_p_p_vx_state_buddy_contact) {
        VxClientProxyJNI.vx_state_buddy_contact_list_create(i, SWIGTYPE_p_p_p_vx_state_buddy_contact.getCPtr(sWIGTYPE_p_p_p_vx_state_buddy_contact));
    }

    public static void vx_state_buddy_contact_list_free(SWIGTYPE_p_p_vx_state_buddy_contact sWIGTYPE_p_p_vx_state_buddy_contact, int i) {
        VxClientProxyJNI.vx_state_buddy_contact_list_free(SWIGTYPE_p_p_vx_state_buddy_contact.getCPtr(sWIGTYPE_p_p_vx_state_buddy_contact), i);
    }

    public static void vx_state_buddy_create(SWIGTYPE_p_p_vx_state_buddy sWIGTYPE_p_p_vx_state_buddy) {
        VxClientProxyJNI.vx_state_buddy_create(SWIGTYPE_p_p_vx_state_buddy.getCPtr(sWIGTYPE_p_p_vx_state_buddy));
    }

    public static void vx_state_buddy_free(vx_state_buddy_t com_vivox_service_vx_state_buddy_t) {
        VxClientProxyJNI.vx_state_buddy_free(vx_state_buddy_t.getCPtr(com_vivox_service_vx_state_buddy_t), com_vivox_service_vx_state_buddy_t);
    }

    public static void vx_state_buddy_group_create(SWIGTYPE_p_p_vx_state_buddy_group sWIGTYPE_p_p_vx_state_buddy_group) {
        VxClientProxyJNI.vx_state_buddy_group_create(SWIGTYPE_p_p_vx_state_buddy_group.getCPtr(sWIGTYPE_p_p_vx_state_buddy_group));
    }

    public static void vx_state_buddy_group_free(vx_state_buddy_group_t com_vivox_service_vx_state_buddy_group_t) {
        VxClientProxyJNI.vx_state_buddy_group_free(vx_state_buddy_group_t.getCPtr(com_vivox_service_vx_state_buddy_group_t), com_vivox_service_vx_state_buddy_group_t);
    }

    public static void vx_state_buddy_group_list_create(int i, SWIGTYPE_p_p_p_vx_state_buddy_group sWIGTYPE_p_p_p_vx_state_buddy_group) {
        VxClientProxyJNI.vx_state_buddy_group_list_create(i, SWIGTYPE_p_p_p_vx_state_buddy_group.getCPtr(sWIGTYPE_p_p_p_vx_state_buddy_group));
    }

    public static void vx_state_buddy_group_list_free(SWIGTYPE_p_p_vx_state_buddy_group sWIGTYPE_p_p_vx_state_buddy_group, int i) {
        VxClientProxyJNI.vx_state_buddy_group_list_free(SWIGTYPE_p_p_vx_state_buddy_group.getCPtr(sWIGTYPE_p_p_vx_state_buddy_group), i);
    }

    public static void vx_state_buddy_list_create(int i, SWIGTYPE_p_p_p_vx_state_buddy sWIGTYPE_p_p_p_vx_state_buddy) {
        VxClientProxyJNI.vx_state_buddy_list_create(i, SWIGTYPE_p_p_p_vx_state_buddy.getCPtr(sWIGTYPE_p_p_p_vx_state_buddy));
    }

    public static void vx_state_buddy_list_free(SWIGTYPE_p_p_vx_state_buddy sWIGTYPE_p_p_vx_state_buddy, int i) {
        VxClientProxyJNI.vx_state_buddy_list_free(SWIGTYPE_p_p_vx_state_buddy.getCPtr(sWIGTYPE_p_p_vx_state_buddy), i);
    }

    public static void vx_state_connector_create(SWIGTYPE_p_p_vx_state_connector sWIGTYPE_p_p_vx_state_connector) {
        VxClientProxyJNI.vx_state_connector_create(SWIGTYPE_p_p_vx_state_connector.getCPtr(sWIGTYPE_p_p_vx_state_connector));
    }

    public static void vx_state_connector_free(vx_state_connector_t com_vivox_service_vx_state_connector_t) {
        VxClientProxyJNI.vx_state_connector_free(vx_state_connector_t.getCPtr(com_vivox_service_vx_state_connector_t), com_vivox_service_vx_state_connector_t);
    }

    public static void vx_state_connector_list_create(int i, SWIGTYPE_p_p_p_vx_state_connector sWIGTYPE_p_p_p_vx_state_connector) {
        VxClientProxyJNI.vx_state_connector_list_create(i, SWIGTYPE_p_p_p_vx_state_connector.getCPtr(sWIGTYPE_p_p_p_vx_state_connector));
    }

    public static void vx_state_connector_list_free(SWIGTYPE_p_p_vx_state_connector sWIGTYPE_p_p_vx_state_connector, int i) {
        VxClientProxyJNI.vx_state_connector_list_free(SWIGTYPE_p_p_vx_state_connector.getCPtr(sWIGTYPE_p_p_vx_state_connector), i);
    }

    public static vx_state_account_t vx_state_connector_t_get_state_accounts_item(vx_state_connector_t com_vivox_service_vx_state_connector_t, int i) {
        long vx_state_connector_t_get_state_accounts_item = VxClientProxyJNI.vx_state_connector_t_get_state_accounts_item(vx_state_connector_t.getCPtr(com_vivox_service_vx_state_connector_t), com_vivox_service_vx_state_connector_t, i);
        if (vx_state_connector_t_get_state_accounts_item == 0) {
            return null;
        }
        return new vx_state_account_t(vx_state_connector_t_get_state_accounts_item, false);
    }

    public static void vx_state_participant_create(SWIGTYPE_p_p_vx_state_participant sWIGTYPE_p_p_vx_state_participant) {
        VxClientProxyJNI.vx_state_participant_create(SWIGTYPE_p_p_vx_state_participant.getCPtr(sWIGTYPE_p_p_vx_state_participant));
    }

    public static void vx_state_participant_free(vx_state_participant_t com_vivox_service_vx_state_participant_t) {
        VxClientProxyJNI.vx_state_participant_free(vx_state_participant_t.getCPtr(com_vivox_service_vx_state_participant_t), com_vivox_service_vx_state_participant_t);
    }

    public static void vx_state_participant_list_create(int i, SWIGTYPE_p_p_p_vx_state_participant sWIGTYPE_p_p_p_vx_state_participant) {
        VxClientProxyJNI.vx_state_participant_list_create(i, SWIGTYPE_p_p_p_vx_state_participant.getCPtr(sWIGTYPE_p_p_p_vx_state_participant));
    }

    public static void vx_state_participant_list_free(SWIGTYPE_p_p_vx_state_participant sWIGTYPE_p_p_vx_state_participant, int i) {
        VxClientProxyJNI.vx_state_participant_list_free(SWIGTYPE_p_p_vx_state_participant.getCPtr(sWIGTYPE_p_p_vx_state_participant), i);
    }

    public static void vx_state_session_create(SWIGTYPE_p_p_vx_state_session sWIGTYPE_p_p_vx_state_session) {
        VxClientProxyJNI.vx_state_session_create(SWIGTYPE_p_p_vx_state_session.getCPtr(sWIGTYPE_p_p_vx_state_session));
    }

    public static void vx_state_session_free(vx_state_session_t com_vivox_service_vx_state_session_t) {
        VxClientProxyJNI.vx_state_session_free(vx_state_session_t.getCPtr(com_vivox_service_vx_state_session_t), com_vivox_service_vx_state_session_t);
    }

    public static void vx_state_session_list_create(int i, SWIGTYPE_p_p_p_vx_state_session sWIGTYPE_p_p_p_vx_state_session) {
        VxClientProxyJNI.vx_state_session_list_create(i, SWIGTYPE_p_p_p_vx_state_session.getCPtr(sWIGTYPE_p_p_p_vx_state_session));
    }

    public static void vx_state_session_list_free(SWIGTYPE_p_p_vx_state_session sWIGTYPE_p_p_vx_state_session, int i) {
        VxClientProxyJNI.vx_state_session_list_free(SWIGTYPE_p_p_vx_state_session.getCPtr(sWIGTYPE_p_p_vx_state_session), i);
    }

    public static vx_state_participant_t vx_state_session_t_get_state_participants_item(vx_state_session_t com_vivox_service_vx_state_session_t, int i) {
        long vx_state_session_t_get_state_participants_item = VxClientProxyJNI.vx_state_session_t_get_state_participants_item(vx_state_session_t.getCPtr(com_vivox_service_vx_state_session_t), com_vivox_service_vx_state_session_t, i);
        if (vx_state_session_t_get_state_participants_item == 0) {
            return null;
        }
        return new vx_state_participant_t(vx_state_session_t_get_state_participants_item, false);
    }

    public static void vx_state_sessiongroup_create(SWIGTYPE_p_p_vx_state_sessiongroup sWIGTYPE_p_p_vx_state_sessiongroup) {
        VxClientProxyJNI.vx_state_sessiongroup_create(SWIGTYPE_p_p_vx_state_sessiongroup.getCPtr(sWIGTYPE_p_p_vx_state_sessiongroup));
    }

    public static void vx_state_sessiongroup_free(vx_state_sessiongroup_t com_vivox_service_vx_state_sessiongroup_t) {
        VxClientProxyJNI.vx_state_sessiongroup_free(vx_state_sessiongroup_t.getCPtr(com_vivox_service_vx_state_sessiongroup_t), com_vivox_service_vx_state_sessiongroup_t);
    }

    public static void vx_state_sessiongroup_list_create(int i, SWIGTYPE_p_p_p_vx_state_sessiongroup sWIGTYPE_p_p_p_vx_state_sessiongroup) {
        VxClientProxyJNI.vx_state_sessiongroup_list_create(i, SWIGTYPE_p_p_p_vx_state_sessiongroup.getCPtr(sWIGTYPE_p_p_p_vx_state_sessiongroup));
    }

    public static void vx_state_sessiongroup_list_free(SWIGTYPE_p_p_vx_state_sessiongroup sWIGTYPE_p_p_vx_state_sessiongroup, int i) {
        VxClientProxyJNI.vx_state_sessiongroup_list_free(SWIGTYPE_p_p_vx_state_sessiongroup.getCPtr(sWIGTYPE_p_p_vx_state_sessiongroup), i);
    }

    public static vx_state_session_t vx_state_sessiongroup_t_get_state_sessions_item(vx_state_sessiongroup_t com_vivox_service_vx_state_sessiongroup_t, int i) {
        long vx_state_sessiongroup_t_get_state_sessions_item = VxClientProxyJNI.vx_state_sessiongroup_t_get_state_sessions_item(vx_state_sessiongroup_t.getCPtr(com_vivox_service_vx_state_sessiongroup_t), com_vivox_service_vx_state_sessiongroup_t, i);
        if (vx_state_sessiongroup_t_get_state_sessions_item == 0) {
            return null;
        }
        return new vx_state_session_t(vx_state_sessiongroup_t_get_state_sessions_item, false);
    }

    public static String vx_strdup(String str) {
        return VxClientProxyJNI.vx_strdup(str);
    }

    public static void vx_string_list_create(int i, SWIGTYPE_p_p_p_char sWIGTYPE_p_p_p_char) {
        VxClientProxyJNI.vx_string_list_create(i, SWIGTYPE_p_p_p_char.getCPtr(sWIGTYPE_p_p_p_char));
    }

    public static void vx_string_list_free(SWIGTYPE_p_p_char sWIGTYPE_p_p_char) {
        VxClientProxyJNI.vx_string_list_free(SWIGTYPE_p_p_char.getCPtr(sWIGTYPE_p_p_char));
    }

    public static int vx_uninitialize() {
        return VxClientProxyJNI.vx_uninitialize();
    }

    public static void vx_unregister_logging_handler(SWIGTYPE_p_f_p_void__void sWIGTYPE_p_f_p_void__void, SWIGTYPE_p_void sWIGTYPE_p_void) {
        VxClientProxyJNI.vx_unregister_logging_handler(SWIGTYPE_p_f_p_void__void.getCPtr(sWIGTYPE_p_f_p_void__void), SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void));
    }

    public static void vx_unregister_message_notification_handler(SWIGTYPE_p_f_p_void__void sWIGTYPE_p_f_p_void__void, SWIGTYPE_p_void sWIGTYPE_p_void) {
        VxClientProxyJNI.vx_unregister_message_notification_handler(SWIGTYPE_p_f_p_void__void.getCPtr(sWIGTYPE_p_f_p_void__void), SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void));
    }

    public static void vx_user_channel_create(SWIGTYPE_p_p_vx_user_channel sWIGTYPE_p_p_vx_user_channel) {
        VxClientProxyJNI.vx_user_channel_create(SWIGTYPE_p_p_vx_user_channel.getCPtr(sWIGTYPE_p_p_vx_user_channel));
    }

    public static void vx_user_channel_free(vx_user_channel_t com_vivox_service_vx_user_channel_t) {
        VxClientProxyJNI.vx_user_channel_free(vx_user_channel_t.getCPtr(com_vivox_service_vx_user_channel_t), com_vivox_service_vx_user_channel_t);
    }

    public static void vx_user_channels_create(int i, SWIGTYPE_p_p_p_vx_user_channel sWIGTYPE_p_p_p_vx_user_channel) {
        VxClientProxyJNI.vx_user_channels_create(i, SWIGTYPE_p_p_p_vx_user_channel.getCPtr(sWIGTYPE_p_p_p_vx_user_channel));
    }

    public static void vx_user_channels_free(SWIGTYPE_p_p_vx_user_channel sWIGTYPE_p_p_vx_user_channel, int i) {
        VxClientProxyJNI.vx_user_channels_free(SWIGTYPE_p_p_vx_user_channel.getCPtr(sWIGTYPE_p_p_vx_user_channel), i);
    }

    public static void vx_voice_font_create(SWIGTYPE_p_p_vx_voice_font sWIGTYPE_p_p_vx_voice_font) {
        VxClientProxyJNI.vx_voice_font_create(SWIGTYPE_p_p_vx_voice_font.getCPtr(sWIGTYPE_p_p_vx_voice_font));
    }

    public static void vx_voice_font_free(vx_voice_font_t com_vivox_service_vx_voice_font_t) {
        VxClientProxyJNI.vx_voice_font_free(vx_voice_font_t.getCPtr(com_vivox_service_vx_voice_font_t), com_vivox_service_vx_voice_font_t);
    }

    public static void vx_voice_font_list_create(int i, SWIGTYPE_p_p_p_vx_voice_font sWIGTYPE_p_p_p_vx_voice_font) {
        VxClientProxyJNI.vx_voice_font_list_create(i, SWIGTYPE_p_p_p_vx_voice_font.getCPtr(sWIGTYPE_p_p_p_vx_voice_font));
    }

    public static void vx_voice_font_list_free(SWIGTYPE_p_p_vx_voice_font sWIGTYPE_p_p_vx_voice_font, int i) {
        VxClientProxyJNI.vx_voice_font_list_free(SWIGTYPE_p_p_vx_voice_font.getCPtr(sWIGTYPE_p_p_vx_voice_font), i);
    }

    public static int vx_vxr_file_close(SWIGTYPE_p_void sWIGTYPE_p_void) {
        return VxClientProxyJNI.vx_vxr_file_close(SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void));
    }

    public static int vx_vxr_file_get_frame_count(SWIGTYPE_p_void sWIGTYPE_p_void, SWIGTYPE_p_int sWIGTYPE_p_int) {
        return VxClientProxyJNI.vx_vxr_file_get_frame_count(SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void), SWIGTYPE_p_int.getCPtr(sWIGTYPE_p_int));
    }

    public static int vx_vxr_file_move_to_frame(SWIGTYPE_p_void sWIGTYPE_p_void, int i) {
        return VxClientProxyJNI.vx_vxr_file_move_to_frame(SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void), i);
    }

    public static int vx_vxr_file_open(String str, String str2, SWIGTYPE_p_p_void sWIGTYPE_p_p_void) {
        return VxClientProxyJNI.vx_vxr_file_open(str, str2, SWIGTYPE_p_p_void.getCPtr(sWIGTYPE_p_p_void));
    }

    public static int vx_vxr_file_read_frame(SWIGTYPE_p_void sWIGTYPE_p_void, SWIGTYPE_p_void sWIGTYPE_p_void2, int i, SWIGTYPE_p_int sWIGTYPE_p_int, SWIGTYPE_p_vx_recording_frame_type_t sWIGTYPE_p_vx_recording_frame_type_t) {
        return VxClientProxyJNI.vx_vxr_file_read_frame(SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void), SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void2), i, SWIGTYPE_p_int.getCPtr(sWIGTYPE_p_int), SWIGTYPE_p_vx_recording_frame_type_t.getCPtr(sWIGTYPE_p_vx_recording_frame_type_t));
    }

    public static int vx_vxr_file_write_frame(SWIGTYPE_p_void sWIGTYPE_p_void, vx_recording_frame_type_t com_vivox_service_vx_recording_frame_type_t, SWIGTYPE_p_void sWIGTYPE_p_void2, int i) {
        return VxClientProxyJNI.vx_vxr_file_write_frame(SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void), com_vivox_service_vx_recording_frame_type_t.swigValue(), SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void2), i);
    }

    public static vx_message_base_t vx_wait_for_message(int i) {
        long vx_wait_for_message = VxClientProxyJNI.vx_wait_for_message(i);
        if (vx_wait_for_message == 0) {
            return null;
        }
        return new vx_message_base_t(vx_wait_for_message, false);
    }

    public static vx_event_type vx_xml_to_event(String str, SWIGTYPE_p_p_void sWIGTYPE_p_p_void, SWIGTYPE_p_p_char sWIGTYPE_p_p_char) {
        return vx_event_type.swigToEnum(VxClientProxyJNI.vx_xml_to_event(str, SWIGTYPE_p_p_void.getCPtr(sWIGTYPE_p_p_void), SWIGTYPE_p_p_char.getCPtr(sWIGTYPE_p_p_char)));
    }

    public static vx_request_type vx_xml_to_request(String str, SWIGTYPE_p_p_void sWIGTYPE_p_p_void, SWIGTYPE_p_p_char sWIGTYPE_p_p_char) {
        return vx_request_type.swigToEnum(VxClientProxyJNI.vx_xml_to_request(str, SWIGTYPE_p_p_void.getCPtr(sWIGTYPE_p_p_void), SWIGTYPE_p_p_char.getCPtr(sWIGTYPE_p_p_char)));
    }

    public static vx_response_type vx_xml_to_response(String str, SWIGTYPE_p_p_void sWIGTYPE_p_p_void, SWIGTYPE_p_p_char sWIGTYPE_p_p_char) {
        return vx_response_type.swigToEnum(VxClientProxyJNI.vx_xml_to_response(str, SWIGTYPE_p_p_void.getCPtr(sWIGTYPE_p_p_void), SWIGTYPE_p_p_char.getCPtr(sWIGTYPE_p_p_char)));
    }

    public static vx_req_base_t xml_to_request(String str) {
        long xml_to_request = VxClientProxyJNI.xml_to_request(str);
        if (xml_to_request == 0) {
            return null;
        }
        return new vx_req_base_t(xml_to_request, false);
    }
}
