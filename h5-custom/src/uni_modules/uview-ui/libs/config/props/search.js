/*
 * @Author       : LQ
 * @Description  :
 * @version      : 1.0
 * @Date         : 2021-08-20 16:44:21
 * @LastAuthor   : LQ
 * @lastTime     : 2021-08-20 17:19:45
 * @FilePath     : /u-view2.0/uview-ui/libs/config/props/search.js
 */
export default {
    // search
    search: {
        shape: 'round',
        bgColor: '#fafafa',
        placeholder: '请输入关键字',
        clearabled: true,
        focus: false,
        showAction: true,
        actionStyle: () => ({}),
        actionText: '搜索',
        inputAlign: 'left',
        inputStyle: () => ({}),
        disabled: false,
        borderColor: 'transparent',
        searchIconColor: '#939393',
        searchIconSize: 22,
        color: '#000',
        placeholderColor: '#939393',
        searchIcon: 'search',
        margin: '0',
        animation: false,
        value: '',
        maxlength: '-1',
        height: 32,
        label: null
    }
}
