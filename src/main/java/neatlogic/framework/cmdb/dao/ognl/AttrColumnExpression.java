/*
 *
 * Copyright (C) 2025  TechSure Co., Ltd.  All Rights Reserved.
 * This file is part of the NeatLogic software.
 * Licensed under the NeatLogic Sustainable Use License (NSUL), Version 4.x – 2025.
 * You may use this file only in compliance with the License.
 * See the LICENSE file distributed with this work for the full license text.
 * Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
 */

package neatlogic.framework.cmdb.dao.ognl;

import neatlogic.framework.cmdb.dto.ci.AttrVo;

/** 根据模型属性元数据生成配置项的动态列查询表达式。 */
public class AttrColumnExpression {

    /** 日期类列在 JDBC 读取前将历史全零日期转为空，保留正常值的原列类型。 */
    public static String render(AttrVo attr) {
        String column = attr.getCiTableName() + ".`" + attr.getId() + "`";
        String type = attr.getType();
        if ("date".equalsIgnoreCase(type) || "datetime".equalsIgnoreCase(type)) {
            return "CASE WHEN LEFT(CAST(" + column + " AS CHAR), 10) = '0000-00-00' THEN NULL ELSE " + column + " END";
        }
        return column;
    }
}
